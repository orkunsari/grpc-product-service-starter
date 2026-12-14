package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import com.google.protobuf.InvalidProtocolBufferException;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {
    public static void main(String[] args) throws InterruptedException, InvalidProtocolBufferException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub blockingStub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // --- Task 4.1: Unary RPC calls (3 existing products) ---
            System.out.println("=== Task 4.1: Unary GetProduct ===");
            int[] sampleIds = {101, 102, 105};
            for (int id : sampleIds) {
                Product p = blockingStub.getProduct(ProductRequest.newBuilder().setProductId(id).build());
                printProduct(p);
            }

            System.out.println("\n=== Task 4.1: Unary GetAvailableProducts ===");
            ProductListResponse availableResponse =
                    blockingStub.getAvailableProducts(ProductListRequest.newBuilder().build());
            System.out.println("Total available products: " + availableResponse.getProductsCount());
            for (Product p : availableResponse.getProductsList()) {
                printProduct(p);
            }

            // --- Task 4.2: Error handling (NOT_FOUND) ---
            System.out.println("\n=== Task 4.2: Error Handling (NOT_FOUND) ===");
            try {
                blockingStub.getProduct(ProductRequest.newBuilder().setProductId(404).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Caught expected exception -> Status: " + e.getStatus().getCode()
                        + " | Description: " + e.getStatus().getDescription());
            }

            // --- Task 4.3: Deadline (DEADLINE_EXCEEDED) ---
            System.out.println("\n=== Task 4.3: Deadline (2s timeout) ===");
            try {
                blockingStub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Verified DEADLINE_EXCEEDED: " + e.getStatus().getDescription());
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            // --- Task 4.4: Server Streaming ---
            System.out.println("\n=== Task 4.4: Server Streaming (StreamProducts) ===");
            Iterator<Product> streamIterator =
                    blockingStub.streamProducts(ProductListRequest.newBuilder().build());
            while (streamIterator.hasNext()) {
                Product streamedProduct = streamIterator.next();
                System.out.print("[Streamed] ");
                printProduct(streamedProduct);
            }

            // --- Task 5.1: Protobuf Serialization & Deserialization ---
            System.out.println("\n=== Task 5.1: Protobuf Serialization ===");
            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = request.toByteArray();
            StringBuilder hexOutput = new StringBuilder();
            for (byte value : data) {
                hexOutput.append(String.format("%02X ", value & 0xFF));
            }
            System.out.println("Serialized Hex (ID=150): " + hexOutput.toString().trim());

            ProductRequest decoded = ProductRequest.parseFrom(data);
            System.out.println("Deserialized Product ID: " + decoded.getProductId());

        } finally {
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    private static void printProduct(Product p) {
        System.out.printf("ID: %d | Name: %s | Category: %s | Price: $%.2f | Available: %b | Rating: %.1f%n",
                p.getProductId(), p.getName(), p.getCategory(), p.getPrice(), p.getAvailable(), p.getRating());
    }
}