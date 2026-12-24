/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.strukturdata;

import com.mycompany.sistem_distribusi.model.Paket;
import java.util.ArrayList;
import java.io.Serializable;

/**
 *
 * @author attau
 */


public class SllPaket implements Serializable {
   private NodePaket head = null;
   private static final long serialVersionUID = 1L;

   public SllPaket() {
   }

   public ArrayList<Paket> toArrayList() {
      ArrayList var1 = new ArrayList();

      for(NodePaket var2 = this.head; var2 != null; var2 = var2.getBerikut()) {
         var1.add(var2.getData());
      }

      return var1;
   }

   public void insertLast(Paket var1) {
      NodePaket var2 = new NodePaket(var1);
      if (this.head == null) {
         this.head = var2;
      } else {
         NodePaket var3;
         for(var3 = this.head; var3.berikut != null; var3 = var3.berikut) {
         }

         var3.berikut = var2;
      }
   }

   public Paket search(String var1) {
      for(NodePaket var2 = this.head; var2 != null; var2 = var2.berikut) {
         if (var2.data.getIdPaket().equals(var1)) {
            return var2.data;
         }
      }

      return null;
   }

   public boolean contains(String var1) {
      return this.search(var1) != null;
   }

   public boolean isEmpty() {
      return this.head == null;
   }

   public void printAll() {
      NodePaket var1 = this.head;
      if (var1 == null) {
         System.out.println("Belum ada paket.");
      } else {
         while(var1 != null) {
            System.out.println(var1.data.toString());
            var1 = var1.berikut;
         }

      }
   }

   public NodePaket getHead() {
      return this.head;
   }

   public boolean remove(String var1) {
      NodePaket var2 = this.head;

      for(NodePaket var3 = null; var2 != null; var2 = var2.berikut) {
         if (var2.data.getIdPaket().equals(var1)) {
            if (var3 == null) {
               this.head = var2.berikut;
            } else {
               var3.berikut = var2.berikut;
            }

            return true;
         }

         var3 = var2;
      }

      return false;
   }
}

