package repository;

import model.entidades.Professor;

public class ProfessorRepository extends EntidadeRepository<Professor> {

    public ProfessorRepository() {
        super(Professor.class);
    }
    
}
