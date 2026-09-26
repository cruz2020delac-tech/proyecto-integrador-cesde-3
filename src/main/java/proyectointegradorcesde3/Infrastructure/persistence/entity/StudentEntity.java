package proyectointegradorcesde3.Infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "code")
    private String code;

    @Column(name = "document_number")
    private String documentNumber;

    @Column(name = "birth_date")
    private String birthDate;

    @Column(name = "user_id")
    private Long userId;

    public StudentEntity() {}

    public StudentEntity(Long studentId, String firstName, String lastName, String code, String documentNumber, String birthDate, Long userId) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.code = code;
        this.documentNumber = documentNumber;
        this.birthDate = birthDate;
        this.userId = userId;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}