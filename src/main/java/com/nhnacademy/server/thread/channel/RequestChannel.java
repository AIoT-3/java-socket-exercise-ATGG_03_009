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

import java.util.LinkedList;
import java.util.Queue;

public class RequestChannel {

    private final Queue<Executable> requestQueue;
    private static long QUEUE_MAX_SIZE = 10;

    private final long queueSize;

    public RequestChannel() {
        //TODO#1-1 responseQueue를 LinkedList를 이용해서 초기화 합니다.
        this(QUEUE_MAX_SIZE);
    }

    public RequestChannel(long queueSize) {
        if(queueSize<0){
            throw new IllegalArgumentException();
        }

        this.queueSize = queueSize;
        this.requestQueue = new LinkedList<>();
    }

    public synchronized void addJob(Executable executable){
        //TODO#1-2 where 조건이 requestQueue.size() >= QUEUE_MAX_SIZE 이면 대기 합니다.
        while(requestQueue.size() >= QUEUE_MAX_SIZE){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }//일꾼들이 일을해야하는데 대기를함
        // 작업대기열을 공유 오래걸리는애 1명 오래안걸리는애 1명이있는데 오래안걸리는친구가 더많은 작업을함

        //TODO#1-3 requestQueue에 executable을 추가히고 대기하고 있는 thread를 깨웁니다.
        requestQueue.add(executable);
        notifyAll();
    }

    public synchronized Executable getJob(){
        //TODO#1-4 requestQueue.isEmpty() 이면 대기 합니다.
        while(requestQueue.isEmpty()){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        //TODO#1-5 requestQueue에서 작업을 반환하고 대기하고 있는 thread를 깨웁니다.
        notifyAll();
        //대기하고있는 생산자 소비자 일단 다깨움 생산자가 소비자자리채우고 소비자가 생산자 자리를채움
        //그냥 notify() 쓰면 생산자 또는 소비자 랜덤으로 1개만 깨움 생산자가 생산자 깨우고 소비자가 소비자를 깨울수가있음
        //이게 블록킹큐 할일이 없을때 조절을 해줌
        return requestQueue.poll();
    }

}


