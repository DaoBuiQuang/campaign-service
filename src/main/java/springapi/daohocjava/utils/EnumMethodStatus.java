//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package springapi.daohocjava.utils;

public enum EnumMethodStatus {
    SUCCESS,
    ERROR;

    public Boolean get() {
        Boolean var10000;
        switch (this) {
            case SUCCESS -> var10000 = true;
            case ERROR -> var10000 = false;
            default -> throw new IncompatibleClassChangeError();
        }

        return var10000;
    }
}
