package com.example.router_troubleshooting_service.collections;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarkerResponse {
    private String id;
    private String CPUUsage;
    private String crash_count;
    private String DeviceUpTime;
    private String ethernet_link_1_status;
    private String last_reboot_reason_split;
    private String MemInfoFree;
    private String MemInfoTotal;
    private String wan_down;
    private String cellular_interface_1_sim_status;
    private String ppp_interface_1_connection_status;
    private String ip_interface_1_status;
    private String ip_interface_4_stats_bytesreceived;
    private String ip_interface_4_stats_bytessent;
    private String ip_interface_4_stats_errorsreceived;
    private String ip_interface_4_stats_errorssent;
    private String wifi_radio_1_status;
    private String wifi_radio_2_status;
    private String wifi_ssid_1_status;
    private String wifi_ssid_2_status;
    private String wifi_ssid_2_enable;
    private String wifi_ssid_1_enable;
    private String cellular_status;
    private String cellular_interface_1_radiosignal_rssi;
    private String cellular_interface_1_radiosignal_snr;
    private String cellular_interface_1_radiosignal_rsrp;
    private String cellular_interface_1_radiosignal_rsrq;
    private String ethernet_interface_1_macaddress;
    private String ethernet_interface_1_maxbitrate;
    private String ethernet_interface_1_name;
    private String ethernet_interface_1_stats_bytesreceived;
    private String ethernet_interface_1_stats_bytessent;
    private String ethernet_interface_1_stats_discardpacketreceived;
    private String ethernet_interface_1_stats_discardpacketsent;
    private String ethernet_interface_1_stats_errorreceived;
    private String ethernet_interface_1_stats_errorsent;
    private String ethernet_interface_1_stats_packetreceived;
    private String ethernet_interface_1_stats_packetsent;
    private String ethernet_interface_1_stats_unicastpacketreceived;
    private String ethernet_interface_1_stats_unicastpacketsent;
    private String ethernet_interface_1_status;
}
