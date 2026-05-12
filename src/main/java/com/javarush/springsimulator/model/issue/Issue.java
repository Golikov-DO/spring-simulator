package com.javarush.springsimulator.model.issue;

import com.javarush.springsimulator.model.user.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_issue")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    String title;
    String content;
    LocalDateTime created;
    LocalDateTime modified;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.created = now;
        this.modified = now; // При создании modified равен created
    }

    @PreUpdate
    protected void onUpdate() {
        this.modified = LocalDateTime.now(); // Обновляется при каждом изменении
    }
}
