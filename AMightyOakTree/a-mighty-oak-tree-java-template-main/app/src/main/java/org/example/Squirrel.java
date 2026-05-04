package org.example;

public class Squirrel {

    //Considered Squirrels as my 'nodes'

    private String name;
    private Squirrel left = null;
    private Squirrel right = null;
   
    Squirrel(String name) {
        this.name = name;
    }
   
    public String getName() {
        return this.name;
    }

    public void setLeft(Squirrel left) {
        this.left = left;
    }

    public void setRight(Squirrel right) {
        this.right = right;
    }

    public Squirrel getLeftChild() {
        if (this.left == null) System.out.println("No left child for " + this.name);
        return this.left;
    }

    public Squirrel getRightChild() {
        if (this.right == null) System.out.println("No right child for " + this.name);
        return this.right;
    }

    public void setLeftChild(Squirrel child) {
        if (this.left == null) this.left = child;
        else System.out.println("Left child already exists for " + this.name);
    }

    public void setRightChild(Squirrel child) {
        if (this.right == null) this.right = child;
        else System.out.println("Right child already exists for " + this.name);
    }

  }
