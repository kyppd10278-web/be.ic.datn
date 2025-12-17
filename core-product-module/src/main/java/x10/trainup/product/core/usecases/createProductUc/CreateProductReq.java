package x10.trainup.product.core.usecases.createProductUc;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductReq {

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 2, max = 255, message = "Tên sản phẩm phải từ 2-255 ký tự")
    private String name;

    @NotBlank(message = "Mô tả sản phẩm không được để trống")
    @Size(min = 10, max = 5000, message = "Mô tả phải từ 10-5000 ký tự")
    private String description;

    @NotBlank(message = "ID danh mục không được để trống")
    private String categoryId;

    @NotBlank(message = "Thương hiệu không được để trống")
    @Size(min = 2, max = 100, message = "Thương hiệu phải từ 2-100 ký tự")
    private String brand;

    @NotNull(message = "Danh sách màu không được null")
    @NotEmpty(message = "Sản phẩm phải có ít nhất 1 màu")
    @Size(max = 10, message = "Tối đa 10 màu cho mỗi sản phẩm")
    @Valid
    private List<ColorVariantReq> colors ;
}