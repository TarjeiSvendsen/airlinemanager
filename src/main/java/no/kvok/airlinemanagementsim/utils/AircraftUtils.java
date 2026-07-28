package no.kvok.airlinemanagementsim.utils;


import no.kvok.airlinemanagementsim.aircraft.options.AircraftOption;
import no.kvok.airlinemanagementsim.aircraft.options.ExtraFuelTankOption;
import no.kvok.airlinemanagementsim.aircraft.options.WingletOption;
import no.kvok.airlinemanagementsim.aircraft.type.AircraftType;
import tools.jackson.databind.JsonNode;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class AircraftUtils {


    /**
     * Parses available upgrade options from a supplied {@link JsonNode}
     * @param node the supplied node
     * @return a new object descending from {@link AircraftOption}, such as {@link ExtraFuelTankOption}, or {@link WingletOption}
     */
    public static AircraftOption determineAndConstructOption(JsonNode node){
        return switch (node.get("type").asString()) {
            case "fuelTank" -> new ExtraFuelTankOption();
            case "winglets" -> new WingletOption();
            case null, default -> throw new RuntimeException("This option has not been implemented yet, somehow...");
        };
    }

    /**
     * Parses the {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.WeightInfo} from the supplied JsonNode
     * @param node the JsonNode containing the weightInfo as seen in a318.json
     * @return a new {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.WeightInfo} object.
     */
    public static AircraftType.WeightInfo parseWeightInfo(JsonNode node){
        return new AircraftType.WeightInfo(
                node.get("mtow").asInt(),
                node.get("empty").asInt(),
                node.get("maxFuelWeight").asInt(),
                node.get("maxPayload").asInt());
    }

    /**
     * Parses the price for an aircraft type from the supplied {@link JsonNode}
     * @param node the supplied {@link JsonNode}
     * @return a new {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.PriceInfo} object.
     */
    public static AircraftType.PriceInfo parsePriceInfo(JsonNode node){
        return new AircraftType.PriceInfo(
                node.get("new").asInt(),
                node.get("used").get("basePrice").asInt(),
                node.get("used").get("ageOffset").asInt()
        );
    }

    /**
     * Parses an engine option from the supplied {@link JsonNode}
     * @param node the supplied {@link JsonNode}
     * @return a new {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.EngineOption} object.
     */
    public static AircraftType.EngineOption parseEngineOption(JsonNode node){
        return new AircraftType.EngineOption(node.get("manufacturer").asString(),
                node.get("name").asString(),
                node.get("fuelKgPerKm").asDouble(),
                node.get("thrustKN").asDouble(),
                node.get("range").asDouble(),
                node.get("landingDistance").asInt(),
                node.get("takeoffDistance").asInt(),
                node.get("priceIncrease").asInt());
    }

    /**
     * Parses the development milestones for an aircraft type from the supplied {@link JsonNode}
     * @param node the supplied {@link JsonNode}
     * @return a new {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.DevelopmentMilestones} object.
     */
    public static AircraftType.DevelopmentMilestones parseDevelopmentMilestones(JsonNode node){
        return new AircraftType.DevelopmentMilestones(
                CommonFileUtils.parseDate(node.get("launchDate").asString()),
                CommonFileUtils.parseDate(node.get("firstFlight").asString()),
                CommonFileUtils.parseDate(node.get("certification").asString()),
                CommonFileUtils.parseDate(node.get("enteredService").asString())
        );
    }

    /**
     * Parses the development milestones for an aircraft type from the supplied {@link JsonNode}
     * @param node the supplied {@link JsonNode}
     * @return a new {@link no.kvok.airlinemanagementsim.aircraft.type.AircraftType.DevelopmentMilestones} object.
     */
    public static AircraftType.LiveryInformation parseLiveryInfo(JsonNode node){
        Map<String,String> engineNames = new HashMap<>(6);
        for (JsonNode engineNode : node.get("engineOptions")){
            engineNames.put(engineNode.get("name").asString(),engineNode.get("short").asString());
        }
        return new AircraftType.LiveryInformation(
                engineNames,
                node.get("baseLocation").asString(),
                new Point(node.get("flag").get("pos").get("x").asInt(),node.get("flag").get("pos").get("y").asInt()),
                new Point(node.get("flag").get("size").get("width").asInt(),node.get("flag").get("size").get("height").asInt()),
                new Point(node.get("text").get("pos").get("x").asInt(),node.get("text").get("pos").get("y").asInt()),
                node.get("text").get("size").asInt()
        );
    }
}
