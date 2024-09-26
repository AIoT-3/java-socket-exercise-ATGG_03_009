/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.server.thread.channel;

import com.nhnacademy.server.method.response.impl.LoginResponse;
import com.nhnacademy.server.runable.MessageServer;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

@Slf4j
class SessionTest {
    LoginResponse loginResponse;

    @BeforeEach
    void setUp(){
        Session.initializeId("marco");
    }

    @Test
    @Order(1)
    void getCurrentId() {
        Assertions.assertEquals("marco",Session.getCurrentId());
    }

    @Test
    @Order(2)
    void isLogin() {
        Assertions.assertTrue(Session.isLogin());
    }

    @Test
    @Order(3)
    void reset() {
        Session.reset();
        Assertions.assertNull(Session.getCurrentId());
    }

    @Test
    @Order(4)
    @DisplayName("isLogin() in new Thread")
    void thread() {
        new Thread(() -> {
            Assertions.assertFalse(Session.isLogin());
        });
    }

}