package in.sbm.social.media.models;


import jakarta.persistence.*;

@Entity
public class SocialProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

//     map to the social user yani foreign key ke jarurat nahi h
    @OneToOne(mappedBy = "socialProfile")
//    @JoinColumn(name = "social_user")
    private SocialUser socialUser;
}
