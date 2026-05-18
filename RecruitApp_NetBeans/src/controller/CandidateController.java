package controller;

import dao.CandidateDAO;
import model.Candidate;

import java.sql.SQLException;
import java.util.List;

public class CandidateController {
    private CandidateDAO dao;

    public CandidateController() {
        dao = new CandidateDAO();
    }

    public List<Candidate> getAllCandidates() throws SQLException {
        return dao.getAll();
    }

    public void addCandidate(String name, String path, double writing, double coding, double interview) throws SQLException {
        Candidate c = new Candidate(name, path, writing, coding, interview);
        dao.insert(c);
    }

    public void updateCandidate(int id, String name, String path, double writing, double coding, double interview) throws SQLException {
        Candidate c = new Candidate(id, name, path, writing, coding, interview);
        dao.update(c);
    }

    public void deleteCandidate(int id) throws SQLException {
        dao.delete(id);
    }

    public boolean isValidScore(double score) {
        return score >= 0 && score <= 100;
    }
}
