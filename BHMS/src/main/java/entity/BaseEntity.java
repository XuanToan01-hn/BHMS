package entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.io.Serializable;
import java.time.LocalDate;

@MappedSuperclass
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

    @CreatedBy
    @Column(name = "CreatedBy", updatable = false)
    private String createdBy;

    @CreationTimestamp
    @Column(name = "CreatedDate", updatable = false)
    private LocalDate createdDate;

    @LastModifiedBy
    @Column(name = "UpdatedBy")
    private String updatedBy;

    @UpdateTimestamp
    @Column(name = "UpdatedDate")
    private LocalDate updatedDate;
}

