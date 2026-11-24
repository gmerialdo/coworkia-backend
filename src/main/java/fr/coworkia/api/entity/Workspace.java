package fr.coworkia.api.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name="workspaces",
    uniqueConstraints = {
        @UniqueConstraint(
            name="uk_workspaces_zone_code",
            columnNames = {"zone_id", "code"}
        )
    }
)
public class Workspace {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=50)
    private String code;

    @ManyToOne(fetch=FetchType.LAZY, optional = false)
    @JoinColumn(name="zone_id", nullable = false)
    private Zone zone;

    public Workspace() {
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Zone getZone() {
        return zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }
}
