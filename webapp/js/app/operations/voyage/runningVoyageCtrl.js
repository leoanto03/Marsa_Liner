'use strict';

app.controller('runningVoyageCtrl', [
    '$scope', '$interval', '$timeout', '$http', 'logger',
    function($scope, $interval, $timeout, $http, logger) {

        function updateLiveDateTime() {
            const dateTimeElement = document.getElementById('liveDateTime');
            if (!dateTimeElement) return;

            const now = new Date();
            const options = { day: '2-digit', month: 'short', year: 'numeric' };
            const formattedDate = now.toLocaleDateString('en-GB', options).toUpperCase();
            const formattedTime = now.toLocaleTimeString('en-GB', { hour: '2-digit', minute: '2-digit' });

            dateTimeElement.textContent = `${formattedDate} - ${formattedTime}`;
        }

        setInterval(updateLiveDateTime, 1000);
        updateLiveDateTime();

        $scope.voyageData = [];

        function loadVoyages() {
            var url = 'app/RCASupport/getRunningVoyageList';
            $http.post(url).success(function(result) {
                if (result.success === true && result.runningVoyageList?.length > 0) {
                    $scope.voyageData = result.runningVoyageList;
                    populateVoyageRows();
                    startMarqueeScroll();
                }
            }).error(function(err) {
                // logger && logger.logError("Error fetching voyages");
            });
        }

        function populateVoyageRows() {
            const tbody = document.getElementById("voyageData");
            if (!tbody) return;
            tbody.innerHTML = '';

            $scope.voyageData.forEach(voyage => {
                const tr = document.createElement("tr");
                const fields = [
                    voyage.vesselName,
                    voyage.voyageNo,
                    voyage.currentPosition,
                    voyage.sector,
                    voyage.startDate,
                    voyage.endDate,
                    voyage.startPort,
                    voyage.endPort
                ];
                fields.forEach(cell => {
                    const td = document.createElement("td");
                    td.textContent = cell || "-";
                    tr.appendChild(td);
                });
                tbody.appendChild(tr);
            });
        }

        let marqueeInterval = null;
        let isHovered = false;

        function startMarqueeScroll() {
            const container = document.getElementById('scrollContainer');
            const tbody = document.getElementById('voyageData');
            if (!container || !tbody) return;

            let scrollSpeed = 1;
            let scrollPos = 0;

            // Clear any old interval
            if (marqueeInterval) clearInterval(marqueeInterval);

            marqueeInterval = setInterval(() => {
                if (!isHovered) {
                    scrollPos = container.scrollTop + scrollSpeed;
                    const maxScroll = container.scrollHeight - container.clientHeight;
                    if (scrollPos >= maxScroll) {
                        scrollPos = 0; // Restart from top
                    }
                    container.scrollTop = scrollPos;
                }
            }, 70);

            container.addEventListener('mouseenter', () => {
                isHovered = true;
            });

            container.addEventListener('mouseleave', () => {
                isHovered = false;
            });
        }

        // Initial load
        setInterval(loadVoyages,20*60*1000);
        loadVoyages();
        
    }
]);
