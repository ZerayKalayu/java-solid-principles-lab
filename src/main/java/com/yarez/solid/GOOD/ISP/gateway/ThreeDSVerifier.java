package com.yarez.solid.GOOD.ISP.gateway;

public interface ThreeDSVerifier {
    boolean verify3DS(String token);
}
