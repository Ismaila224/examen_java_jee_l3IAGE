package sn.iage.isi.examenmicrofinance.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private LocalDate dateNaissance;

    @Column(nullable = false)
    private String telephone;

    @Column
    private String email;

    @Column
    private String adresse;

    @Column(nullable = false, unique = true)
    private String numeroPiece;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Statut statut;

    @OneToMany(mappedBy = "client")
    @Builder.Default
    private List<Account> accounts = new ArrayList<>();

    public enum Statut {ACTIF, INACTIF}
}