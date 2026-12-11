package HomeWork_M1;

public final class Immutable_Class {

    private final ClassPerson innerPerson;

    public Immutable_Class( String name, int age ) {
        this.innerPerson = new ClassPerson( name, age );
    }
    public ClassPerson getInnerPerson()
    {
        return innerPerson.copy();
    }

    public static class ClassPerson {
        private String name;
        private int age;

        protected ClassPerson(String name, int age) {
            this.name = name;
            this.age = age;
        }

        private ClassPerson copy() {
            return new ClassPerson( name, age );
        }
        @Override
        public String toString() {
            return name + " " + age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }
}

