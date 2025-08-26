
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Map;
import java.util.HashMap;

public class WeddingComplex { public static Map<String, String> createBestCouple(Map<String, List<String>> proposers, Map<String, List<String>> acceptors) {
        // Inverse preference ranking for acceptors
        Map<String, Map<String, Integer>> acceptorRanks = new HashMap<>();
        for (Map.Entry<String, List<String>> entry : acceptors.entrySet()) {
            String acceptor = entry.getKey();
            List<String> prefs = entry.getValue();
            Map<String, Integer> ranks = new HashMap<>();
            for (int i = 0; i < prefs.size(); i++) {
                ranks.put(prefs.get(i), i); // Lower index = higher preference
            }
            acceptorRanks.put(acceptor, ranks);
        }

        // Queue of free proposers
        Queue<String> freeProposers = new LinkedList<>(proposers.keySet());

        // Track proposals made
        Map<String, Integer> proposerNextIndex = new HashMap<>();
        for (String p : proposers.keySet()) {
            proposerNextIndex.put(p, 0);
        }

        // Engagements: acceptor -> proposer
        Map<String, String> engagements = new HashMap<>();

        while (!freeProposers.isEmpty()) {
            String proposer = freeProposers.poll();
            List<String> prefs = proposers.get(proposer);
            int index = proposerNextIndex.get(proposer);

            if (index >= prefs.size()) {
                continue; // No one left to propose to
            }

            String acceptor = prefs.get(index);
            proposerNextIndex.put(proposer, index + 1);

            if (!engagements.containsKey(acceptor)) {
                // Acceptor is free — match
                engagements.put(acceptor, proposer);
            } else {
                String currentPartner = engagements.get(acceptor);
                // Decide whether to switch to new proposer
                int currentRank = acceptorRanks.get(acceptor).get(currentPartner);
                int newRank = acceptorRanks.get(acceptor).get(proposer);

                if (newRank < currentRank) {
                    // Acceptor prefers new proposer
                    engagements.put(acceptor, proposer);
                    freeProposers.add(currentPartner); // Old partner becomes free again
                } else {
                    // Rejected — proposer remains free
                    freeProposers.add(proposer);
                }
            }
        }

        // Flip the map to: proposer -> acceptor
        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, String> e : engagements.entrySet()) {
            result.put(e.getValue(), e.getKey());
        }

        return result;
    }
}