package cl.checkpoint.biblioteca.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "material")
public class Material {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El titulo es obligatorio")
  @Size(max = 120, message = "El titulo admite hasta 120 caracteres")
  @Column(nullable = false, length = 120)
  private String titulo;

  @NotBlank(message = "El tipo es obligatorio")
  @Pattern(regexp = "LIBRO|JUEGO|COMIC|REVISTA|OTRO", message = "El tipo debe ser LIBRO, JUEGO, COMIC, REVISTA u OTRO")
  @Column(nullable = false, length = 20)
  private String tipo;

  /** Si no se envia al crear, el material queda disponible. */
  @Column(nullable = false)
  private Boolean disponible;

  public Long getId() {
    return id;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String value) {
    this.titulo = value;
  }

  public String getTipo() {
    return tipo;
  }

  public void setTipo(String value) {
    this.tipo = value;
  }

  public Boolean getDisponible() {
    return disponible;
  }

  public void setDisponible(Boolean value) {
    this.disponible = value;
  }
}
