package in.vish.VerifX.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name ="user")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data

public class UserEntity {


    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)

    private long id;

    @Column(unique = true)
    private String userId;
    private  String name;
    @Column(unique = true)
    private  String email;
    private  String password;
    private  String verifyOtp;
    private  Boolean isAccountVerified;
    private  long verifyOtpExpiredAt;
    private  String resetOtp;
    private  long resetOtpExpiredAt;

    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;
    @UpdateTimestamp
    private Timestamp updateAt;
}
