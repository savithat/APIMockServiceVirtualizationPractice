package org.mock.api;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class WireMockSetUp
{
    private static WireMockServer wireMockServer;
    public static void startWireMockServer(){
        wireMockServer = new WireMockServer(8090);
        WireMock.configureFor("localhost",8090);
        wireMockServer.start();
    }

    public static void stopWireMockServer(){
        wireMockServer.stop();
    }
}
