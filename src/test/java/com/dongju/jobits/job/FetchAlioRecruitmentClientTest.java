package com.dongju.jobits.job;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FetchAlioRecruitmentClientTest {

    @Test
    void Encoding_키와_공백이_섞여도_Decoding_키로_정리한다() {
        assertEquals("ab+c/d==", FetchAlioRecruitmentClient.normalizeKey("ab+c/d=="));
        assertEquals("ab+c/d==", FetchAlioRecruitmentClient.normalizeKey("ab%2Bc%2Fd%3D%3D"));
        assertEquals("ab+c/d==", FetchAlioRecruitmentClient.normalizeKey("  ab+c/d==\n"));
    }
}
