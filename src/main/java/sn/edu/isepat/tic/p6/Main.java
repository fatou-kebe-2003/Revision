package sn.edu.isepat.tic.p6;


import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;




//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("dfePU");
        EntityManager em=emf.createEntityManager();



        //Dubut transaction
        em.getTransaction().begin();

        em.getTransaction().commit();
        em.close();
        emf.close();

    }
}

