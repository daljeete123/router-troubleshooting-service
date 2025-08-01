package com.example.router_troubleshooting_service.collections;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Document("markers")
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Marker {
    @Id
    private String id;

    @JsonProperty("Device.DeviceInfo.ProcessStatus.CPUUsage")
    private String CPUUsage;

    @JsonProperty("crash_count")
    private String crash_count;

    @JsonProperty("Device.DeviceInfo.UpTime")
    private String DeviceUpTime;

    @JsonProperty("Device.Ethernet.Link.1.Status")
    private String ethernet_link_1_status;

    @JsonProperty("Device.DeviceInfo.X_RDKCENTRAL-COM_LastRebootReason")
    private String last_reboot_reason_split;

    @JsonProperty("Device.DeviceInfo.MemoryStatus.Free")
    private String MemInfoFree;

    @JsonProperty("Device.DeviceInfo.MemoryStatus.Total")
    private String MemInfoTotal;

    @JsonProperty("wan_down")
    private String wan_down;

    @JsonProperty("Device.Cellular.Interface.1.SIM.Status")
    private String cellular_interface_1_sim_status;

    @JsonProperty("Device.PPP.Interface.1.ConnectionStatus")
    private String ppp_interface_1_connection_status;

    @JsonProperty("Device.IP.Interface.1.Status")
    private String ip_interface_1_status;

    @JsonProperty("Device.IP.Interface.4.Stats.BytesReceived")
    private String ip_interface_4_stats_bytesreceived;

    @JsonProperty("Device.IP.Interface.4.Stats.BytesSent")
    private String ip_interface_4_stats_bytessent;

    @JsonProperty("Device.IP.Interface.4.Stats.ErrorsReceived")
    private String ip_interface_4_stats_errorsreceived;

    @JsonProperty("Device.IP.Interface.4.Stats.ErrorsSent")
    private String ip_interface_4_stats_errorssent;

    @JsonProperty("Device.WiFi.Radio.1.Status")
    private String wifi_radio_1_status;

    @JsonProperty("Device.WiFi.Radio.2.Status")
    private String wifi_radio_2_status;

    @JsonProperty("Device.WiFi.SSID.1.Status")
    private String wifi_ssid_1_status;

    @JsonProperty("Device.WiFi.SSID.2.Status")
    private String wifi_ssid_2_status;

    @JsonProperty("Device.WiFi.SSID.2.Enable")
    private String wifi_ssid_2_enable;

    @JsonProperty("Device.WiFi.SSID.1.Enable")
    private String wifi_ssid_1_enable;

    @JsonProperty("Device.Cellular.X_RDK_Status")
    private String cellular_status;

    @JsonProperty("Device.Cellular.Interface.1.X_RDK_RadioSignal.Rssi")
    private String cellular_interface_1_radiosignal_rssi;

    @JsonProperty("Device.Cellular.Interface.1.X_RDK_RadioSignal.Snr")
    private String cellular_interface_1_radiosignal_snr;

    @JsonProperty("Device.Cellular.Interface.1.X_RDK_RadioSignal.Rsrp")
    private String cellular_interface_1_radiosignal_rsrp;

    @JsonProperty("Device.Cellular.Interface.1.X_RDK_RadioSignal.Rsrq")
    private String cellular_interface_1_radiosignal_rsrq;

    @JsonProperty("Device.Ethernet.Interface.1.MACAddress")
    private String ethernet_interface_1_macaddress;

    @JsonProperty("Device.Ethernet.Interface.1.MaxBitRate")
    private String ethernet_interface_1_maxbitrate;

    @JsonProperty("Device.Ethernet.Interface.1.Name")
    private String ethernet_interface_1_name;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.BytesReceived")
    private String ethernet_interface_1_stats_bytesreceived;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.BytesSent")
    private String ethernet_interface_1_stats_bytessent;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.DiscardPacketsReceived")
    private String ethernet_interface_1_stats_discardpacketreceived;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.DiscardPacketsSent")
    private String ethernet_interface_1_stats_discardpacketsent;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.ErrorsReceived")
    private String ethernet_interface_1_stats_errorreceived;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.ErrorsSent")
    private String ethernet_interface_1_stats_errorsent;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.PacketsReceived")
    private String ethernet_interface_1_stats_packetreceived;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.PacketsSent")
    private String ethernet_interface_1_stats_packetsent;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.UnicastPacketsReceived")
    private String ethernet_interface_1_stats_unicastpacketreceived;

    @JsonProperty("Device.Ethernet.Interface.1.Stats.UnicastPacketsSent")
    private String ethernet_interface_1_stats_unicastpacketsent;

    @JsonProperty("Device.Ethernet.Interface.1.Status")
    private String ethernet_interface_1_status;
}
