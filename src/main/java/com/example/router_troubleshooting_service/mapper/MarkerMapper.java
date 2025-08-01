package com.example.router_troubleshooting_service.mapper;

import com.example.router_troubleshooting_service.collections.Marker;
import com.example.router_troubleshooting_service.collections.MarkerResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MarkerMapper {

    public List<MarkerResponse> getMarkerResponseList(List<Marker> markers){
        return markers.stream()
                .map(this::toMarkerResponse)
                .collect(Collectors.toList());

    }

    private MarkerResponse toMarkerResponse(Marker marker) {
        MarkerResponse response = new MarkerResponse();

        response.setId(marker.getId());
        response.setCPUUsage(marker.getCPUUsage()); // Device.DeviceInfo.ProcessStatus.CPUUsage
        response.setCrash_count(marker.getCrash_count());
        response.setDeviceUpTime(marker.getDeviceUpTime()); // Device.DeviceInfo.UpTime
        response.setEthernet_link_1_status(marker.getEthernet_link_1_status()); // Device.Ethernet.Link.1.Status
        response.setLast_reboot_reason_split(marker.getLast_reboot_reason_split()); // Device.DeviceInfo.X_RDKCENTRAL-COM_LastRebootReason
        response.setMemInfoFree(marker.getMemInfoFree()); // Device.DeviceInfo.MemoryStatus.Free
        response.setMemInfoTotal(marker.getMemInfoTotal()); // Device.DeviceInfo.MemoryStatus.Total
        response.setWan_down(marker.getWan_down());

        response.setCellular_interface_1_sim_status(marker.getCellular_interface_1_sim_status()); // Device.Cellular.Interface.1.SIM.Status
        response.setPpp_interface_1_connection_status(marker.getPpp_interface_1_connection_status()); // Device.PPP.Interface.1.ConnectionStatus
        response.setIp_interface_1_status(marker.getIp_interface_1_status()); // Device.IP.Interface.1.Status

        response.setIp_interface_4_stats_bytesreceived(marker.getIp_interface_4_stats_bytesreceived()); // Device.IP.Interface.4.Stats.BytesReceived
        response.setIp_interface_4_stats_bytessent(marker.getIp_interface_4_stats_bytessent()); // Device.IP.Interface.4.Stats.BytesSent
        response.setIp_interface_4_stats_errorsreceived(marker.getIp_interface_4_stats_errorsreceived()); // Device.IP.Interface.4.Stats.ErrorsReceived
        response.setIp_interface_4_stats_errorssent(marker.getIp_interface_4_stats_errorssent()); // Device.IP.Interface.4.Stats.ErrorsSent

        response.setWifi_radio_1_status(marker.getWifi_radio_1_status()); // Device.WiFi.Radio.1.Status
        response.setWifi_radio_2_status(marker.getWifi_radio_2_status()); // Device.WiFi.Radio.2.Status
        response.setWifi_ssid_1_status(marker.getWifi_ssid_1_status()); // Device.WiFi.SSID.1.Status
        response.setWifi_ssid_2_status(marker.getWifi_ssid_2_status()); // Device.WiFi.SSID.2.Status
        response.setWifi_ssid_2_enable(marker.getWifi_ssid_2_enable()); // Device.WiFi.SSID.2.Enable
        response.setWifi_ssid_1_enable(marker.getWifi_ssid_1_enable()); // Device.WiFi.SSID.1.Enable

        response.setCellular_status(marker.getCellular_status()); // Device.Cellular.X_RDK_Status
        response.setCellular_interface_1_radiosignal_rssi(marker.getCellular_interface_1_radiosignal_rssi()); // Device.Cellular.Interface.1.X_RDK_RadioSignal.Rssi
        response.setCellular_interface_1_radiosignal_snr(marker.getCellular_interface_1_radiosignal_snr()); // Device.Cellular.Interface.1.X_RDK_RadioSignal.Snr
        response.setCellular_interface_1_radiosignal_rsrp(marker.getCellular_interface_1_radiosignal_rsrp()); // Device.Cellular.Interface.1.X_RDK_RadioSignal.Rsrp
        response.setCellular_interface_1_radiosignal_rsrq(marker.getCellular_interface_1_radiosignal_rsrq()); // Device.Cellular.Interface.1.X_RDK_RadioSignal.Rsrq

        response.setEthernet_interface_1_macaddress(marker.getEthernet_interface_1_macaddress()); // Device.Ethernet.Interface.1.MACAddress
        response.setEthernet_interface_1_maxbitrate(marker.getEthernet_interface_1_maxbitrate()); // Device.Ethernet.Interface.1.MaxBitRate
        response.setEthernet_interface_1_name(marker.getEthernet_interface_1_name()); // Device.Ethernet.Interface.1.Name

        response.setEthernet_interface_1_stats_bytesreceived(marker.getEthernet_interface_1_stats_bytesreceived()); // Device.Ethernet.Interface.1.Stats.BytesReceived
        response.setEthernet_interface_1_stats_bytessent(marker.getEthernet_interface_1_stats_bytessent()); // Device.Ethernet.Interface.1.Stats.BytesSent
        response.setEthernet_interface_1_stats_discardpacketreceived(marker.getEthernet_interface_1_stats_discardpacketreceived()); // Device.Ethernet.Interface.1.Stats.DiscardPacketsReceived
        response.setEthernet_interface_1_stats_discardpacketsent(marker.getEthernet_interface_1_stats_discardpacketsent()); // Device.Ethernet.Interface.1.Stats.DiscardPacketsSent
        response.setEthernet_interface_1_stats_errorreceived(marker.getEthernet_interface_1_stats_errorreceived()); // Device.Ethernet.Interface.1.Stats.ErrorsReceived
        response.setEthernet_interface_1_stats_errorsent(marker.getEthernet_interface_1_stats_errorsent()); // Device.Ethernet.Interface.1.Stats.ErrorsSent
        response.setEthernet_interface_1_stats_packetreceived(marker.getEthernet_interface_1_stats_packetreceived()); // Device.Ethernet.Interface.1.Stats.PacketsReceived
        response.setEthernet_interface_1_stats_packetsent(marker.getEthernet_interface_1_stats_packetsent()); // Device.Ethernet.Interface.1.Stats.PacketsSent
        response.setEthernet_interface_1_stats_unicastpacketreceived(marker.getEthernet_interface_1_stats_unicastpacketreceived()); // Device.Ethernet.Interface.1.Stats.UnicastPacketsReceived
        response.setEthernet_interface_1_stats_unicastpacketsent(marker.getEthernet_interface_1_stats_unicastpacketsent()); // Device.Ethernet.Interface.1.Stats.UnicastPacketsSent

        response.setEthernet_interface_1_status(marker.getEthernet_interface_1_status()); // Device.Ethernet.Interface.1.Status

        return response;
    }

}
