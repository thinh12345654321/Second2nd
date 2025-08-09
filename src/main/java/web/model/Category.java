package web.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Categories")
public class Category {
    
    @Id
    private String id; // ID là kiểu String vì trong DB là VARCHAR(20)

    private String name;
    private String description;
    @Column(name = "is_hot")
	private Boolean isHot;
    
    public Boolean getIsHot() {
        return isHot;
    }

    public void setIsHot(boolean isHot) {
        this.isHot = isHot;
    }



    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("product-category") // Sử dụng JsonManagedReference để tuần tự hóa danh sách products
    private List<Product> products;
    
    
}
