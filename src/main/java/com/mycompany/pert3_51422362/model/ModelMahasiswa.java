/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pert3_51422362.model;

/**
 *
 * @author syyaf
 */
public class ModelMahasiswa {
    
    private int id;
    private String npm;
    private String nama;
    private int semester;
    private float ipk;
    
    public ModelMahasiswa(int id, String npm, String nama, int semester, float ipk){
        this.id = id; 
        this.npm = npm;
        this.nama = nama;
        this.semester = semester;
        this.ipk = ipk;
    }

}
