package com.fullstack.inventory.dto;

import com.fullstack.inventory.model.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
@Schema(description = "Producto retornado por Inventory sin exponer entidad JPA")
public class ProductResponseDTO {

    @Schema(description = "ID del producto", example = "3bc3098b-c839-4f19-b4f0-93991f9c1c24")
    private UUID id;
    @Schema(description = "Nombre del producto", example = "Notebook Lenovo ThinkPad")
    private String name;
    @Schema(description = "SKU unico", example = "NB-LEN-001")
    private String sku;
    @Schema(description = "Stock actual", example = "25")
    private Integer stock;
    @Schema(description = "Stock minimo configurado", example = "5")
    private Integer minimumStock;
    @Schema(description = "Precio unitario", example = "499990")
    private BigDecimal price;
    @Schema(description = "Imagen del producto", example = "https://smartlogix.cl/img/notebook.png")
    private String imageUrl;
    @Schema(description = "Indica si el producto esta activo", example = "true")
    private Boolean active;
    @Schema(description = "Indica si el stock esta bajo minimo", example = "false")
    private Boolean lowStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ProductResponseDTO fromEntity(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .stock(product.getStock())
                .minimumStock(product.getMinimumStock())
                .price(product.getPrice())
                .imageUrl(product.getImageUrl())
                .active(product.getActive())
                .lowStock(product.getStock() <= product.getMinimumStock())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
