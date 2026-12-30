
app.controller('agentPerformanceTrackerCtrl', function($scope, $http, logger, $timeout,$location, $stateParams, $state) { 
    $scope.filter = { country: '', pol: [],vesselCode: [],voyage:[] };
    $scope.agentDataList = [];
    $scope.rawList = [];
    $scope.searchList = [];
    $scope.countryList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.isEdit = false;
    $scope.deletedIds = [];
    $scope.actionFlag = $stateParams.flag || 'A';
    
    // 1. Load Countries on init
    $http.get('btl/Reports/getListOfDropdowns').success(function(data) {
        $scope.countryList = data.countryList;
        $scope.customerList = data.customerTypeList;
       // $scope.podList = data.portList;
    });

    $scope.onCustomerChange = function(row) {
        if (!$scope.customerList || !row.customer) return;

        var selected = $scope.customerList.find(function(c) {
            return c.text === row.customer;
        });

        if (selected) {
            row.customer = selected.text; // show name
            row.custCode = selected.id;       // show ID
        }
    };
    
    // 2. Load Ports when Country changes
    $scope.$watch('filter.country', function(newVal) {
        if (newVal) {
            $http.get('btl/Reports/getcountrybasedport', { params: { country: newVal } })
                .then(function(res) { 
                    $scope.portList = res.data.portList; 

                    // ✅ KEY FIX
                    if ($scope.isEdit && $scope.tempPol) {
                        $scope.filter.pol = angular.copy($scope.tempPol);
                    }

                    $timeout(function () {
                        $("#pol").multiselect('destroy').multiselect({
                            maxHeight: 200,
                            includeSelectAllOption: true,
                            enableFiltering: true,
                            enableCaseInsensitiveFiltering: true,
                            buttonWidth: '100%',
                        });

                        $("#pol").multiselect('rebuild');

                    }, 300);
                });
        } else {
            $scope.portList = [];
            $scope.filter.pol = [];
            $timeout(() => $("#pol").multiselect('rebuild'), 200);
        }
    });

    let fetchTimer;
    $scope.$watchGroup(['filter.country', 'filter.pol'], function(newValues) {
    	if ($scope.isEdit) return;
    	
        const country = newValues[0];
        const pol = newValues[1];
        
        if (!pol || pol.length === 0) {
            $scope.agentDataList = [];
            $scope.rawList = [];
            return;
        }

        if (country && pol && pol.length > 0) {
            if (fetchTimer) $timeout.cancel(fetchTimer);

            // Debounce the API call by 500ms to wait for "Select All" to finish
            fetchTimer = $timeout(function() {
                console.log("Hitting API with POLs:", $scope.filter.pol);
                $scope.search(); 
            }, 500); 
        }
    });

    $scope.$watch('filter.vesselCode', function(newVal) {
        // Stop the watcher from running if we are just loading Edit data
        if ($scope.isEdit || !newVal || newVal.length === 0) return;

        console.log("Vessel changed, updating voyage list...");
        const voyages = getVoyageDropdown(newVal);
        $scope.voyageList = voyages;
        
        $timeout(function () {
            $("#voyage").multiselect('destroy').multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                nonSelectedText: 'Select Voyage',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                buttonWidth: '100%',
            });
            $("#voyage").multiselect('rebuild');
        }, 300);
    });
    						
    
    let voyageTimer; // Add this at the top with other lets

    $scope.$watch('filter.voyage', function(newVal) {
      
        if ($scope.isEdit || !newVal || newVal.length === 0) return;

        if (voyageTimer) $timeout.cancel(voyageTimer);

        voyageTimer = $timeout(function() {
            console.log("Voyage changed, hitting search API...");
            $scope.getsearchdata(); 
        }, 500);
    });
    
    function getVoyageDropdown(selectedVessels) {
        if (!selectedVessels || selectedVessels.length === 0) return [];

        const seen = new Set();

        return $scope.searchList.reduce((acc, item) => {

            if (!selectedVessels.includes(item.id)) return acc;

            const key = (item.vslVoy || "").trim().toUpperCase();
            if (!key || seen.has(key)) return acc;

            seen.add(key);

            acc.push({
                text: item.text,
                vslVoy: key
            });

            return acc;

        }, []);
    }
    
    $scope.fpodList = [];
    $scope.fpod = [];

    $http.get('transbooking/request/forcastfpod').success(function(datas) {
        if (datas && datas.fpodList) {
            $scope.fpodList = datas.fpodList; // Keep the actual API data
            angular.forEach(datas.fpodList, function(value) {
                $scope.fpod.push(value.id);
            });
        }
    }).error(function(data, status) {
        console.error("Failed to fetch FPOD list. Status:", status, data);
    });

    // 3. Search logic
    $scope.search = function() {

        $http.post('btl/Reports/getAgentSpecificForecast', {
            country: $scope.filter.country,
            polList: $scope.filter.pol
        }).then(function(res) {

            // 🔥 CHANGE: Add unique ID
            $scope.searchList = (res.data.forecastDtlList || []).map((r, i) => {
                r._id = Date.now() + "_" + i;
                r.tons = Number(r.tons) || 0;
                return r;
            });
            
            console.log($scope.searchList);
            
            const forecastList = $scope.searchList;

         // 1. Vessel dropdown (unique id + text)
         const vesselDropdown = [];
         const vesselMap = {};

         forecastList.forEach(item => {
             if (!vesselMap[item.id]) {
                 vesselMap[item.id] = true;
                 vesselDropdown.push({
                     id: item.id,
                     text: item.text
                 });
             }
         });

         $scope.vesselList = vesselDropdown;
         
         $timeout(function () {
             $("#vessel_id").multiselect('destroy').multiselect({
                 maxHeight: 200,
                 nonSelectedText: 'Select Vessel',
                 includeSelectAllOption: true,
                 enableFiltering: true,
                 enableCaseInsensitiveFiltering: true,
                 buttonWidth: '100%',
             });

             $("#vessel_id").multiselect('rebuild');

         }, 300);
         console.log("Vessel Dropdown:", $scope.vesselList);
         
         
         


           // $scope.podMap = res.data.podMap || {};
            $scope.podMap = $scope.formatPodMap(res.data.podMap || {});
            $scope.processDataWithSubTotals();
        });
    };
    
    $scope.getsearchdata = function() {
        if (!$scope.filter.voyage || $scope.filter.voyage.length === 0) return;

        $scope.isTableLoading = true; // Start loader immediately

        $http.post('btl/Reports/getsearchdata', {
            country: $scope.filter.country,
            polList: $scope.filter.pol,
            voyageList: $scope.filter.voyage ? [$scope.filter.voyage] : []
        }).then(function(res) {

            // CHECK BACKEND STATUS
            if (res.data.success === false) {

       
                logger.logError(res.data.message);
                $scope.rawList = [];
                $scope.tableData = [];
                $scope.displayedCollection = [];
                $scope.rowCollection = [];
                $scope.agentDataList = [];
                $scope.podMap = {};

                $timeout(function () {
                    $scope.rawList = [];
                    $scope.displayedCollection = [];
                });

                return;
            }

            // Update the list
            $scope.rawList = (res.data.forecastDtlList || []).map((r, i) => {

                r._id = "row_" + i + "_" + new Date().getTime();
                r.tons = Number(r.tons) || 0;

                return r;
            });

            // Update the POD Map
            $scope.podMap = $scope.formatPodMap(res.data.podMap || {});

            // Process the table
            $scope.processDataWithSubTotals();

        }).catch(function(error) {

            console.error(error);

            alert("Something went wrong while fetching data");

        }).finally(function() {

            $timeout(function() {
                $scope.isTableLoading = false;
            }, 200);

        });
    };
    

    
// $scope.getFilteredPods = function(vslVoy) {
// if (!$scope.podMap || !vslVoy) return [];
// return $scope.podMap[vslVoy] || [];
// };
    
    $scope.getFilteredPods = function(vslVoy, pol) {
        if (!$scope.podMap || !vslVoy) return [];
        
        let pods = $scope.podMap[vslVoy] || [];
        
        // Filter out the port that matches the current row's POL
        return pods.filter(function(port) {
            // Ensure we compare trimmed/uppercase strings to avoid mismatch
            return port.id.trim().toUpperCase() !== (pol || "").trim().toUpperCase();
        });
    };

    // Add a specific handler for POD changes for extra safety
    $scope.onPodChange = function(row) {
        if (row.pod && row.pol && row.pod.trim().toUpperCase() === row.pol.trim().toUpperCase()) {
            logger.logError("POD cannot be the same as POL (" + row.pol + ")");
            row.pod = ''; // Reset the selection
        }
        
        if (!$scope.isHyperlink) {
            $scope.processDataWithSubTotals();
        }
        
        if (row.pod) {
            // Example row.pod: "1 - NSICT"
            var parts = row.pod.split("-");
            
            if (parts.length > 1) {
                // Grab the second part and strip the leading/trailing spaces
                var cleanPortName = parts[1].trim(); 
                
                // Assign the cleaned name to FPOD
                row.fpod = cleanPortName; 
            } else {
                // Fallback just in case some PODs don't have a hyphen
                row.fpod = row.pod; 
            }
        } else {
            // Clear FPOD if the user clears the POD dropdown
            row.fpod = null; 
        }
        
    };
    


    
    // ACTUAL BTL belongs to a (voyage, POL) group and the grid renders only one editable
    // cell per group, on the rowspan leader. Push the entered value onto every row of the
    // group so the save payload carries it whichever row the server reads first, and so
    // the group stays internally consistent in performance_tracker.
    $scope.onBtlChange = function(row) {

        if (!row || !$scope.rawList) return;

        let voyage = (row.vslVoy || '').toString().trim().toUpperCase();
        let pol    = (row.pol    || '').toString().trim().toUpperCase();

        $scope.rawList.forEach(function(r) {

            if (r.isSubTotal) return;
            if ((r.vslVoy || '').toString().trim().toUpperCase() !== voyage) return;
            if ((r.pol    || '').toString().trim().toUpperCase() !== pol) return;

            r.btlTeu = row.btlTeu;
            r.btlTonnage = row.btlTonnage;
        });
    };

    $scope.processDataWithSubTotals = function() {
        
        // 1. Failsafe: Don't even try to calculate if rawList is missing
        if (!$scope.rawList || !Array.isArray($scope.rawList)) {
            $scope.isTableLoading = false;
            return;
        }

        // 2. Turn on the loader
        $scope.isTableLoading = true;

        // 3. Yield thread to let the UI paint the loader
        $timeout(function() {
            
            try {
                let displayList = [];
                let grandTotal = { f20: 0, f40: 0, f20rf: 0, f40rf: 0 };
                let cleanData = $scope.rawList.filter(r => !r.isSubTotal);

                let groups = {};
                let order = []; 

                cleanData.forEach(item => {
                    let key =
                        (item.vslVoy || '').toString().trim().toUpperCase() + '|' +
                        (item.pol || '').toString().trim().toUpperCase() + '|' +
                        (item.pod || '').toString().trim().toUpperCase();

                    if (!groups[key]) {
                        groups[key] = [];
                        order.push(key);
                    }
                    groups[key].push(item);
                });

                order.forEach(key => {
                    let items = groups[key];
                    
                    // Failsafe: Prevent crash if items array is empty
                    if (!items || items.length === 0) return; 

                    let subT = { f20: 0, f40: 0, f20rf: 0, f40rf: 0,tons: 0 };

                    items.forEach(row => {
                        let f20 = Number(row.f20) || 0;
                        let f40 = Number(row.f40) || 0;
                        let f20rf = Number(row.f20rf) || 0;
                        let f40rf = Number(row.f40rf) || 0;

                        // ACTUAL BTL comes back from the server as a string (performance_tracker
                        // stores btltonnage as numeric and bsa as varchar) and <input type="number">
                        // will not bind a string. Coerce once here -- every load path ends up
                        // calling processDataWithSubTotals, so this is the single choke point.
                        row.btlTeu = (row.btlTeu === null || row.btlTeu === undefined || row.btlTeu === '')
                            ? null : Number(row.btlTeu);
                        row.btlTonnage = (row.btlTonnage === null || row.btlTonnage === undefined || row.btlTonnage === '')
                            ? null : Number(row.btlTonnage);

                        row.teus = (f20 + f20rf) + ((f40 + f40rf) * 2);
                       // row.tons = row.teus * 14;
                        row.isSubTotal = false;

                        row._rowKey = row._id;

                        displayList.push(row);

                        subT.f20 += f20;
                        subT.f40 += f40;
                        subT.f20rf += f20rf;
                        subT.f40rf += f40rf;
                        subT.tons += Number(row.tons) || 0;
                    });

                    let sTeus = (subT.f20 + subT.f20rf) + ((subT.f40 + subT.f40rf) * 2);

                    displayList.push({
                        _rowKey: key + "_subtotal",
                        isSubTotal: true,
                        vslVoy: items[0].vslVoy,
                        eta: items[0].eta, 
                        pol: items[0].pol,
                        pod: items[0].pod,
                        f20: subT.f20,
                        f40: subT.f40,
                        f20rf: subT.f20rf,
                        f40rf: subT.f40rf,
                        teus: sTeus,
                        tons: subT.tons
                    });

                    grandTotal.f20 += subT.f20;
                    grandTotal.f40 += subT.f40;
                    grandTotal.f20rf += subT.f20rf;
                    grandTotal.f40rf += subT.f40rf;
                });

                let currentGroupKey = null;
                let rowspanStartIndex = -1;
                let count = 0;

                for (let i = 0; i < displayList.length; i++) {
                    let row = displayList[i];
                    let rowKey = (row.vslVoy||'') + '|' + (row.eta||'') + '|' + (row.pol||'');

                    if (rowKey !== currentGroupKey) {
                        if (rowspanStartIndex !== -1) {
                            displayList[rowspanStartIndex].vslRowspan = count;
                        }
                        currentGroupKey = rowKey;
                        rowspanStartIndex = i;
                        count = 1;
                        row.showVsl = true; 
                    } else {
                        count++;
                        row.showVsl = false; 
                    }
                }
                
                if (rowspanStartIndex !== -1) {
                    displayList[rowspanStartIndex].vslRowspan = count;
                }

                $scope.agentDataList = displayList;
                $scope.grandTotal = grandTotal;
                $scope.grandTotal.teus = (grandTotal.f20 + grandTotal.f20rf) + ((grandTotal.f40 + grandTotal.f40rf) * 2);
                
                $scope.grandTotal.tons = $scope.rawList
                .filter(r => !r.isSubTotal)
                .reduce((sum, r) => {
                    let val = parseFloat(r.tons);
                    return sum + (isNaN(val) ? 0 : val);
                }, 0);

            } catch (error) {
                console.error("CRITICAL ERROR IN TABLE CALCULATION: ", error);
            } finally {
                $timeout(function() {
                    $scope.isTableLoading = false;
                }, 150); 
            }

        }, 50); 
    };
    
    $scope.formatPodMap = function(rawPodMap) {
        let formatted = {};
        for (let voy in rawPodMap) {
            formatted[voy] = rawPodMap[voy].map(function(port) {
                return { id: port, text: port };
            });
        }
        return formatted;
    };

    // Duplicate row
    $scope.addRow = function(index, currentRow) {

        if (currentRow.isSubTotal) return;

        let newRow = angular.copy(currentRow);
        
        newRow.forecast_id = null;
        newRow._id = Date.now() + "_" + Math.random();

        newRow.f20 = 0;
        newRow.f40 = 0;
        newRow.f20rf = 0;
        newRow.f40rf = 0;

        newRow.vslVoy = currentRow.vslVoy;
        newRow.pol = currentRow.pol;
        newRow.pod = currentRow.pod;

        newRow.cargoType = currentRow.cargoType || '';
        newRow.remarks = '';
        
        let rawIndex = $scope.rawList.findIndex(r => r._id === currentRow._id);

        if (rawIndex !== -1) {
            $scope.rawList.splice(rawIndex + 1, 0, newRow);
        }

        $scope.processDataWithSubTotals();
    };
    
    
    $scope.removeRow = function(rowToRemove) {
        if (rowToRemove.isSubTotal || $scope.isHyperlink) return;

        // Find the index in the rawList
        let rawIndex = $scope.rawList.findIndex(r => r._id === rowToRemove._id);

        if (rawIndex !== -1) {
            // --- NEW LOGIC FOR PERSISTENT DELETE ---
            // If the row has a database ID, track it for deletion
            if (rowToRemove.forecast_id) {
                $scope.deletedIds.push(rowToRemove.forecast_id);
            }
            // ---------------------------------------

            // Remove from UI list
            $scope.rawList.splice(rawIndex, 1);

            // Refresh table
            $scope.processDataWithSubTotals();
            logger.logSuccess("Row removed from view");
        }
    };
    

    $scope.updateCalcs = function() {
        $scope.processDataWithSubTotals(); 
    };
    
    $scope.cargoTypeList = [
        { id: 'Laden', text: 'Laden' },
        { id: 'Empty', text: 'Empty' }
    ];
    
    // SAVE & UPDATE
    $scope.savePerformanceData = function () {
    	let dataToValidate = $scope.rawList.filter(r => !r.isSubTotal);
    	
    	let isValid = true;
        let errorMsg = "";

        for (let i = 0; i < dataToValidate.length; i++) {
            let row = dataToValidate[i];
            let rowNum = i + 1;

            // Check VSL/VOY, ETA, POL, POD
            if (!row.vslVoy || !row.eta || !row.pol || !row.pod || !row.customer) {
                isValid = false;
                errorMsg = "Mandatory fields (VSL/VOY, ETA, POL, POD,CUSTOMER) are missing at row " + rowNum + ".";
                break; 
            }
            
            if (row.pol && row.pod && row.pol === row.pod) {
                isValid = false;
                errorMsg = "POL and POD cannot be the same at row " + rowNum;
                break;
            }
            
        }

        if (!isValid) {
            logger.logError(errorMsg);
            return; 
        }
    	
        // btlTeu / btlTonnage are sent so ACTUAL BTL can be written back to
        // performance_tracker. bsa / tonnage are deliberately NOT sent -- TRADE SERVICE
        // BSA is read-only on this screen, and posting it back would let an agent save
        // freeze a Pre-Voyage Estimation fallback value into the tracker.
        let forecastList = $scope.rawList.filter(r => !r.isSubTotal).map(r => ({
        	forecast_id: r.forecast_id, vslVoy: r.vslVoy, eta: r.eta, pol: r.pol, pod: r.pod,
            customer: r.customer, custCode: r.custCode,cargoType: r.cargoType, remarks: r.remarks,fpod: r.fpod,
            f20: +r.f20 || 0, f40: +r.f40 || 0, f20rf: +r.f20rf || 0, f40rf: +r.f40rf || 0,tons: +r.tons || 0,
            btlTeu: +r.btlTeu || 0, btlTonnage: +r.btlTonnage || 0
        }));
        
        let resultBean = { forecastDtlList: forecastList, country: $scope.filter.country,deletedIds: $scope.deletedIds };

        let url = ($scope.actionFlag === 'E') ? 'btl/Reports/updateAgentPerformance' : 'btl/Reports/saveAgentPerformance';

        $http.post(url, resultBean).then((res) => {
            if (res.data.success) {
            	 $scope.deletedIds = [];
                logger.logSuccess($scope.actionFlag === 'E' ? "Updated Successfully" : "Saved Successfully");
                $state.go('app.reports.dailysalesRptList');
            } else {
                logger.logError(res.data.message);
            }
        });
    };
    
    $scope.cancel = function() {
        $location.path("/dailysalesRpt/salesRptlist");
// $state.reload();
    };
    
    $scope.exportExcel = function() {
        var exportBean = {
            forecastDtlList: $scope.agentDataList,
            country: $scope.filter.country,
            grandTotalF20: $scope.grandTotal.f20,
            grandTotalF40: $scope.grandTotal.f40,
            grandTotalF20rf: $scope.grandTotal.f20rf,
            grandTotalF40rf: $scope.grandTotal.f40rf,
            grandTotalTeus: $scope.grandTotal.teus,
            grandTotalTons: $scope.grandTotal.tons
        };

        $http.post('btl/Reports/exportAgentPerformanceExcel', exportBean).then(function(res) {
            if (res.data.success) {
                window.location.href = 'btl/Reports/downloadExportFile?fileName=' + res.data.message;
            } else {
                logger.logError(res.data.message);
            }
        });
    };
    
    
    // EDit
    
    
    $scope.isEdit = false;
    $scope.initEdit = function () {
        if ($stateParams.voyage && ($stateParams.flag === 'E' || $stateParams.flag === 'V')) {
            $scope.isEdit = true; // Set this FIRST
            var voyageList = $stateParams.voyage.split(',').map(v => v.trim());
            $timeout(() => { $scope.loadForecastByVoyage(voyageList); }, 500);
        } 
        else if ($stateParams.countryCode) {
            $scope.isEdit = true; // Set this FIRST
            $scope.filter.country = $stateParams.countryCode;
            $scope.tempPol = Array.isArray($stateParams.pol) ? $stateParams.pol : [$stateParams.pol];
            $timeout(() => { $scope.loadEditData(); }, 800);
        }
    };
    
    
// $scope.initEdit = function () {
// $scope.isEdit = true; // Set this FIRST
// $scope.filter.country = $stateParams.countryCode;
// $scope.tempPol = Array.isArray($stateParams.pol) ? $stateParams.pol :
// [$stateParams.pol];
// $timeout(() => { $scope.loadEditData(); }, 800);
//        
// };
    

    $scope.initEdit();
    
    $scope.loadEditData = function() {
        $http.post('btl/Reports/getAgentPerformanceEdit', {
            country: $scope.filter.country,
            polList: $scope.filter.pol,
            createdBy:$stateParams.createdBy,
            voyageNo:$stateParams.voyageNo
        }).then(function(res) {

            $scope.rawList = (res.data.forecastDtlList || []).map((r, i) => {
                r._id = Date.now() + "_" + i;
                r.tons = Number(r.tons) || 0;
                return r;
            });

            // $scope.podMap = res.data.podMap || {};
            console.log("Edit rawList:", $scope.rawList);
            $scope.populateEditDropdowns($scope.rawList);
            $scope.podMap = $scope.formatPodMap(res.data.podMap || {});
            $scope.processDataWithSubTotals();
        });
    };
    
    $scope.loadForecastByVoyage = function(voyages) {
        $http.post('btl/Reports/getForecastByVoyageList', {
            vesselCode: $stateParams.vesselName, 
            voyageList: voyages                
        }).then(function(res) {
            $scope.rawList = (res.data.forecastDtlList || []).map((r, i) => {
                r._id = Date.now() + "_" + i;
                r.tons = Number(r.tons) || 0;
                return r;
            });

            if ($scope.rawList.length > 0) {
                $scope.filter.country = $scope.rawList[0].countryCode; 
               
                let rawPols = $scope.rawList.map(item => item.pol || '');
                
                let cleanedPols = rawPols.map(p => {
                    return p.includes('-') ? p.split('-')[1].trim() : p.trim();
                });

                let uniquePols = [...new Set(cleanedPols.filter(p => p !== ""))];

                $scope.filter.pol = uniquePols.join(', ');
                
           // $scope.portList = uniquePols.map(p => ({ id: p, text: p }));
            }

           // $scope.podMap = res.data.podMap || {};
            
            $scope.podMap = $scope.formatPodMap(res.data.podMap || {});
            $scope.processDataWithSubTotals(); 
            
            $timeout(() => { $("#pol").multiselect('rebuild'); }, 200);
        });
    };
    
    $scope.isHyperlink = false;
    
    $scope.initHyperlink = function () {
        $scope.isEdit = true;
        $scope.isHyperlink = true;
        
        var hyperLinkPayload = {
            vessel: $stateParams.vessel,
            voyage: $stateParams.voyageNo,
            pol: $stateParams.pol,
            pod: $stateParams.pod,
            fpod: $stateParams.fpod,
            flag: 'H'
        };

        $timeout(() => {
            $scope.loadHyperlinkData(hyperLinkPayload);
        }, 500);
    };
    
    
    if ($stateParams.flag === 'H') {
        $scope.initHyperlink();
    }
    
    $scope.loadHyperlinkData = function(payload) {
        $http.post('btl/Reports/getAgentPerformanceByHyperlink', payload).then(function(res) {
            
            $scope.rawList = (res.data.forecastDtlList || []).map((r, i) => {
                r._id = Date.now() + "_" + i;
                r.tons = Number(r.tons) || 0;
                return r;
            });

            $scope.podMap = $scope.formatPodMap(res.data.podMap || {});
            $scope.processDataWithSubTotals();
            console.log("POD MAP =", res.data.podMap);
            
        }).catch(function(err) {
            console.error("Hyperlink data fetch failed:", err);
        });
    };
    
    
 // --- NEW: Redirect back to Performance Tracker ---
    $scope.backToPerformanceTracker = function() {
       
        window.history.back();
    };
    
    
    $scope.populateEditDropdowns = function(dataList) {
        if (!dataList || dataList.length === 0) return;

        const vesselMap = {};
        const vesselDropdown = [];
        const voyageMap = {};
        const voyageDropdown = [];
        
        dataList.forEach(item => {
            if (item.id && !vesselMap[item.id]) {
                vesselMap[item.id] = true;
                vesselDropdown.push({ id: item.id, text: item.text });
            }
            if (item.vslVoy && !voyageMap[item.vslVoy]) {
                voyageMap[item.vslVoy] = true;
                voyageDropdown.push({ vslVoy: item.vslVoy });
            }
        });

        $scope.vesselList = vesselDropdown;
        $scope.voyageList = voyageDropdown;

        // ✅ CREATE STRINGS FOR READ-ONLY DISPLAY
        $scope.filter.displayVessels = vesselDropdown.map(v => v.text).join(', ');
        $scope.filter.displayVoyages = voyageDropdown.map(v => v.vslVoy).join(', ');

        // Rebuild multiselect only if NOT in edit mode
        if (!$scope.isEdit) {
            $timeout(function() {
                $("#vessel_id, #voyage").multiselect('destroy').multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    enableFiltering: true,
                    buttonWidth: '100%',
                });
                $("#vessel_id, #voyage").multiselect('rebuild');
            }, 500);
        }
    };
    
  
});