package com.test;

import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Map;
// GET /web02/3?username=dghdfg&pwd=123456&hobby=1&hobby=3 HTTP/1.1 方式 uri 协议版本
// get方式有请求体，可以 放数据
// POST /web02/3 HTTP/1.1


@WebServlet("/3")
public class Servlet3_requestBody extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //请求体

//        获取参数名
        Enumeration<String> all = req.getParameterNames();
        while (all.hasMoreElements()){
            String s = all.nextElement();
            System.out.println(s+","+Arrays.toString(req.getParameterValues(s)));
        }
        System.out.println();
//      直接获取
        System.out.println("username"+req.getParameter("username"));
        System.out.println("pwd:"+req.getParameter("pwd"));
        String[] hobbies = req.getParameterValues("hobby");
        System.out.println(Arrays.toString(hobbies));
        System.out.println();
//        获取参数的map集合
        Map<String, String[]> parameterMap = req.getParameterMap();
        parameterMap.forEach((i,j)->{
            System.out.print(i+":");
            if(j.length>1){
                System.out.print(Arrays.toString(j));
            }else {
                System.out.println(j[0]);
            }
        });
        //获得请求体的非键值对数据数据 json、文件
//       读取字符 json

        BufferedReader reader = req.getReader();
        String b;
        while ((b=reader.readLine())!=null){
            System.out.println();
        }
//        读取字节
        int c;
        ServletInputStream inputStream = req.getInputStream();
       while ((c=inputStream.read())!=-1){
           System.out.println();
       }

        System.out.println(req.getServletPath());//  "/3"


    }



}
