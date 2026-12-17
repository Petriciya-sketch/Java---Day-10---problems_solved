
class Institution {

    Institution() {
        System.out.println("Institution object is created");
    }

    @Override
    protected void finalize() {
        System.out.println("Institution object is destroyed");
    }
}

class College extends Institution {

    College() {
        System.out.println("College object is created");
    }

    @Override
    protected void finalize() {
        System.out.println("College object is destroyed");
    }
}

class Department extends College {

    Department() {
        System.out.println("Department object is created");
    }

    @Override
    protected void finalize() {
        System.out.println("Department object is destroyed");
    }
}

class Main6 {

    public static void main(String[] args) {

        Department d = new Department();

        // Remove the reference to make the object
        // eligible for garbage collection.
        d = null;

        // Request garbage collection.
        System.gc();

    }
}
