package ma.xproce.examenapp.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Action {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    private Double montantObjectif;
    private String etat;
    @ManyToOne
    private Organisateur organisateur;
    @OneToMany(mappedBy = "action")
    private List<Don> dons;
}
