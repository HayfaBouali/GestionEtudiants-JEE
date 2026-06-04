package tn.essat.dao;

import java.util.List;

import tn.essat.model.Etudiant;
import tn.essat.model.Groupe;


public interface IGestion {
public List<Groupe> getAllGpes();
public void addGroupe(Groupe gp);
public Groupe getGroupeById(int id);
public List<Etudiant> getAllEtdsByGpe (int id);
public void addEtudiant(Etudiant etd);
	
	
	
	


}
