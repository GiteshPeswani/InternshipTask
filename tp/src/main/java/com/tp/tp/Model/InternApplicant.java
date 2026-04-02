    package com.tp.tp.Model;


    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;

    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;


    @Entity
    @Table(name="intern_applicants")
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public class InternApplicant {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String email;
        private String phone;
        private String role;
        private String status;
        @Column(name="candidate_response")
        private String candidateResponse;




    }
