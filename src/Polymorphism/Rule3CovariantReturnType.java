package Polymorphism;

//The return type should be the same or subtype of the return type declared in the
// original overridden method in the super class.

class ParentCovariance {

    ParentCovariance returnobject(){


        ParentCovariance obj = new ParentCovariance();
        return obj;
    }
}

public class Rule3CovariantReturnType<Rule3child> extends ParentCovariance {

    @Override
    ParentCovariance returnobject() {

        ParentCovariance obj1 = new ParentCovariance();
        return obj1;

    }

    public static void main(String[] args) {

        Rule3CovariantReturnType obj3 = new Rule3CovariantReturnType();
        obj3.returnobject();

        System.out.println(obj3);

    }
}
