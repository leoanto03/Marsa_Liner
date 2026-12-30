
// 1. Click-to-Edit Directive
app.directive('editableGridCell', function ($timeout) {
    return {
        restrict: 'A',
        scope: {
            cellValue: '=',
            rowContext: '=',
            calculateFn: '&',
            isReadOnly: '=', 
            isText: '@',
            isLink: '=',       // NEW: Flag to enable hyperlink mode
            onLinkClick: '&'   // NEW: Function to call on click
        },
        template: `
            <div ng-show="!isEditMode" 
                 class="view-cell" 
                 ng-click="isLink ? handleLinkClick($event) : enableEdit()" 
                 style="min-height: 25px; cursor: pointer; padding: 4px;">
                
                <span ng-if="!isLink">{{ cellValue !== null && cellValue !== '' && cellValue !== undefined ? cellValue : '-' }}</span>
                
                <a ng-if="isLink" style="color: #0056b3; text-decoration: underline; font-weight: bold;">
                    {{ cellValue !== null && cellValue !== '' && cellValue !== undefined ? cellValue : '-' }}
                </a>
            </div>
            
            <input type="text" 
                   class="form-control input-sm" 
                   ng-model="cellValue" 
                   ng-show="isEditMode" 
                   ng-blur="save()" 
                   ng-keydown="$event.keyCode === 13 && save()"
                   style="width: 100%; padding: 2px; text-align: center; border: 1px solid #007bff; box-shadow: none;" />
        `,
        link: function (scope, element) {
            scope.isEditMode = false;

            scope.handleLinkClick = function(e) {
                e.stopPropagation();
                if (scope.onLinkClick) {
                    scope.onLinkClick({ row: scope.rowContext });
                }
            };

            scope.enableEdit = function () {
                // Prevent editing if it's read-only OR if it's acting as a
				// hyperlink
                if (scope.isReadOnly || scope.isLink) return;
                scope.isEditMode = true;
                $timeout(function () { element.find('input')[0].focus(); }, 50);
            };

            scope.save = function () {
                scope.isEditMode = false;
                if (scope.isText !== 'true') {
                    if (scope.cellValue !== null && scope.cellValue !== '' && scope.cellValue !== undefined) {
                        scope.cellValue = Number(scope.cellValue);
                    } else {
                        scope.cellValue = '';
                    }
                }
                if (scope.calculateFn) scope.calculateFn({ row: scope.rowContext });
            };
        }
    };
});

app.controller('salesRptCtrl', function($scope, $http, $location, logger, $state, $timeout) {
    $scope.handsonData = [];
    $scope.vesselList = [];
    $scope.serviceList = [];
    $scope.voyageList = [];
    $scope.saveFlag = false;
    
    $scope.vesselHeader = {
        vesselName: '', vesselCode: '', serviceCode: '',
        voyage: [], instruction: ''
    };
    

    $scope.tonns = true;
    // --- CHECK STATE PARAMETERS ---
    $scope.isEdit = ($state.params.flag === 'E');
    $scope.isView = ($state.params.flag === 'V');
    $scope.actionFlag = $state.params.flag || '';
    
    if ($state.params.serviceId !== undefined || $state.params.vesselName !== undefined) {
        $scope.vesselHeader.vesselName = $state.params.vesselName; 
        $scope.vesselHeader.vesselCode = $state.params.vesselName;
        $scope.vesselHeader.serviceCode = $state.params.serviceId;
        $scope.voyageId = $state.params.voyage;
    }

 // 2. CORE ROW-LEVEL FORMULAS
    $scope.runFormulas = function(row) {
        var parse = function(val) { return isNaN(parseFloat(val)) || val === null || val === '' ? 0 : parseFloat(val); };

        if (row.projection_20rf === undefined && row.projection_r20 !== undefined) row.projection_20rf = row.projection_r20;
        if (row.booking_20rf === undefined && row.booking_r20 !== undefined) row.booking_20rf = row.booking_r20;
        if (row.loading_20rf === undefined && row.loading_r20 !== undefined) row.loading_20rf = row.loading_r20;

        // Apply Math.round() to all calculated TEUs
        row.projection_teus = Math.round(parse(row.projection_20ft) + parse(row.projection_20rf) + 
                             (parse(row.projection_40ft) * 2) + (parse(row.projection_40rf) * 2));
        
        row.booking_teus = Math.round(parse(row.booking_20ft) + parse(row.booking_20rf) + 
                          (parse(row.booking_40ft) * 2) + (parse(row.booking_40rf) * 2));
        
        row.loading_teus = Math.round(parse(row.loading_20ft) + parse(row.loading_20rf) + 
                          (parse(row.loading_40ft) * 2) + (parse(row.loading_40rf) * 2));
        
        $scope.saveFlag = true; 
    };


    
 // 3. MASTER GROUPING ALGORITHM (Dynamically sums POL groups)
    $scope.processRowSpans = function() {
        if (!$scope.handsonData || $scope.handsonData.length === 0) return;
        
        let currentPortGroup = null;
        
        // PASS 1: Calculate row math & dynamically accumulate sums per POL
        for (let i = 0; i < $scope.handsonData.length; i++) {
            let row = $scope.handsonData[i];
            $scope.runFormulas(row);

            let v1 = row.vesselCode || row.vesselName || "";
            let v2 = i > 0 ? ($scope.handsonData[i-1].vesselCode || $scope.handsonData[i-1].vesselName || "") : "";
            let voy1 = row.voyageNo || row.voyageId || "";
            let voy2 = i > 0 ? ($scope.handsonData[i-1].voyageNo || $scope.handsonData[i-1].voyageId || "") : "";
            let eta1 = row.eta || "";
            let eta2 = i > 0 ? ($scope.handsonData[i-1].eta || "") : "";
            let pol1 = row.pol || "";
            let pol2 = i > 0 ? ($scope.handsonData[i-1].pol || "") : "";

            let isNewPortGroup = i === 0 || (v1 !== v2) || (voy1 !== voy2) || (eta1 !== eta2) || (pol1 !== pol2);

            if (isNewPortGroup) {
                currentPortGroup = {
                    bsa: row.bsa,
                    tonnage: row.tonnage,
                    btlTeu: row.btlTeu,         
                    btlTonnage: row.btlTonnage, 
                    sumForecastTeu: 0,
                    sumBookingTeu: 0,
                    sumLoadTeu: 0,
                    sumLoadTon: 0
                };
            } else {
                row.bsa = currentPortGroup.bsa;
                row.tonnage = currentPortGroup.tonnage;
                row.btlTeu = currentPortGroup.btlTeu;         
                row.btlTonnage = currentPortGroup.btlTonnage; 
            }
            
            currentPortGroup.sumForecastTeu += (Number(row.projection_teus) || 0);
            currentPortGroup.sumBookingTeu += (Number(row.booking_teus) || 0);
            currentPortGroup.sumLoadTeu += (Number(row.loading_teus) || 0);
            currentPortGroup.sumLoadTon += (Number(row.loadingTonnage) || 0);
            
            row._portGroupRef = currentPortGroup;
        }

        // PASS 2: Assign Dynamic Formulas with Math.round() applied
        for (let i = 0; i < $scope.handsonData.length; i++) {
            let row = $scope.handsonData[i];
            let g = row._portGroupRef;
            
            let actBtlTeu = Number(g.btlTeu) || 0;
            let actBtlTon = Number(g.btlTonnage) || 0;
            
            // Rounding applied to Percentages and Variances
            row.btlVsFore = actBtlTeu !== 0 ? Math.round((g.sumForecastTeu / (actBtlTeu * 1.3)) * 100) : 0;
            row.bsaBookingVariance = Math.round(g.sumBookingTeu - g.sumForecastTeu); 
            row.bsaLoadingVariance = Math.round(g.sumLoadTeu - g.sumBookingTeu);     
            row.ff_teus_pct = actBtlTeu !== 0 ? Math.round((g.sumLoadTeu / actBtlTeu) * 100) : 0;
            row.ff_tons_pct = actBtlTon !== 0 ? Math.round((g.sumLoadTon / actBtlTon) * 100) : 0;

            row.vesselSpan = 1; row.showVessel = true;
            row.etaSpan = 1; row.showEta = true; 
        }

       
     // PASS 3: Backwards loop to generate HTML rowspans visually
        for (let i = $scope.handsonData.length - 1; i > 0; i--) {
            let curr = $scope.handsonData[i];
            let prev = $scope.handsonData[i - 1];

            let vCurr = curr.vesselCode || curr.vesselName || "";
            let vPrev = prev.vesselCode || prev.vesselName || "";
            let voyCurr = curr.voyageNo || curr.voyageId || "";
            let voyPrev = prev.voyageNo || prev.voyageId || "";
            let etaCurr = curr.eta || "";
            let etaPrev = prev.eta || "";
            let polCurr = curr.pol || "";
            let polPrev = prev.pol || "";

            // CRITICAL FIX: Establish a strict POL boundary.
            let samePolGroup = (vCurr === vPrev) && (voyCurr === voyPrev) && (polCurr === polPrev);

            // Rowspans MUST break if the POL changes to protect the subtotal
			// colspan.
            let sameEta = samePolGroup && (etaCurr === etaPrev);
            let sameVessel = samePolGroup; 

            if (sameEta) { prev.etaSpan += curr.etaSpan; curr.showEta = false; }
            if (sameVessel) { prev.vesselSpan += curr.vesselSpan; curr.showVessel = false; }
        }
        
        $scope.calculateSubtotals();
    };

    
// // 4. THE SUBTOTAL ENGINE (NO GRAND TOTAL)
// $scope.calculateSubtotals = function() {
// var currentVessel = null;
// var subT = null;
//
// $scope.handsonData.forEach(function(r, index) {
// r.isLastInVessel = false; // Reset flag
//
// let vCode = r.vesselCode || r.vesselName || "";
// let vVoy = r.voyageNo || r.voyageId || "";
// let vKey = vCode + "_" + vVoy;
//
// // Trigger Subtotal boundaries
// if (currentVessel !== vKey) {
// if (index > 0) {
// $scope.handsonData[index - 1].isLastInVessel = true;
// $scope.handsonData[index - 1].vesselSubTotal =
// finalizeSubtotalFormulas(subT);
// }
// currentVessel = vKey;
// subT = {
// bsa_teu: 0, bsa_ton: 0, btl_teu: 0, btl_ton: 0,
// f_20: 0, f_40: 0, f_20rf: 0, f_r40: 0, f_teu: 0, f_ton: 0,
// b_20: 0, b_40: 0, b_20rf: 0, b_r40: 0, b_teu: 0, b_ton: 0,
// l_20: 0, l_40: 0, l_20rf: 0, l_r40: 0, l_teu: 0, l_ton: 0
// };
// }
//
// // Only accumulate grouped headers ONCE per Port
// if (r.showEta) {
// subT.bsa_teu += Number(r.bsa) || 0;
// subT.bsa_ton += Number(r.tonnage) || 0;
// subT.btl_teu += Number(r.btlTeu) || 0;
// subT.btl_ton += Number(r.btlTonnage) || 0;
// }
//
// subT.f_20 += Number(r.projection_20ft) || 0; subT.f_40 +=
// Number(r.projection_40ft) || 0;
// subT.f_20rf += Number(r.projection_20rf) || 0; subT.f_r40 +=
// Number(r.projection_40rf) || 0;
// subT.f_teu += Number(r.projection_teus) || 0; subT.f_ton +=
// Number(r.projectionTonnage) || 0;
//
// subT.b_20 += Number(r.booking_20ft) || 0; subT.b_40 += Number(r.booking_40ft)
// || 0;
// subT.b_20rf += Number(r.booking_20rf) || 0; subT.b_r40 +=
// Number(r.booking_40rf) || 0;
// subT.b_teu += Number(r.booking_teus) || 0; subT.b_ton +=
// Number(r.bookingTonnage) || 0;
//
// subT.l_20 += Number(r.loading_20ft) || 0; subT.l_40 += Number(r.loading_40ft)
// || 0;
// subT.l_20rf += Number(r.loading_20rf) || 0; subT.l_r40 +=
// Number(r.loading_40rf) || 0;
// subT.l_teu += Number(r.loading_teus) || 0; subT.l_ton +=
// Number(r.loadingTonnage) || 0;
// });
//
// if ($scope.handsonData.length > 0) {
// let lastIdx = $scope.handsonData.length - 1;
// $scope.handsonData[lastIdx].isLastInVessel = true;
// $scope.handsonData[lastIdx].vesselSubTotal = finalizeSubtotalFormulas(subT);
// }
// };
    
 // REPLACE YOUR EXISTING calculateSubtotals FUNCTION WITH THIS
// $scope.calculateSubtotals = function() {
// var currentGroup = null;
// var subT = null;
//
// $scope.handsonData.forEach(function(r, index) {
// r.isLastInPol = false; // Changed from isLastInVessel
//
// let vCode = r.vesselCode || r.vesselName || "";
// let vVoy = r.voyageNo || r.voyageId || "";
// let pol = r.pol || "";
//            
// // Include POL in the grouping key
// let groupKey = vCode + "_" + vVoy + "_" + pol;
//
// // Trigger Subtotal boundaries on POL change
// if (currentGroup !== groupKey) {
// if (index > 0) {
// $scope.handsonData[index - 1].isLastInPol = true;
// $scope.handsonData[index - 1].polSubTotal = finalizeSubtotalFormulas(subT);
// }
// currentGroup = groupKey;
// subT = {
// bsa_teu: 0, bsa_ton: 0, btl_teu: 0, btl_ton: 0,
// f_20: 0, f_40: 0, f_20rf: 0, f_r40: 0, f_teu: 0, f_ton: 0,
// b_20: 0, b_40: 0, b_20rf: 0, b_r40: 0, b_teu: 0, b_ton: 0,
// l_20: 0, l_40: 0, l_20rf: 0, l_r40: 0, l_teu: 0, l_ton: 0
// };
// }
//
// // Only accumulate grouped headers ONCE per Port
// if (r.showEta) {
// subT.bsa_teu += Number(r.bsa) || 0;
// subT.bsa_ton += Number(r.tonnage) || 0;
// subT.btl_teu += Number(r.btlTeu) || 0;
// subT.btl_ton += Number(r.btlTonnage) || 0;
// }
//
// subT.f_20 += Number(r.projection_20ft) || 0; subT.f_40 +=
// Number(r.projection_40ft) || 0;
// subT.f_20rf += Number(r.projection_20rf) || 0; subT.f_r40 +=
// Number(r.projection_40rf) || 0;
// subT.f_teu += Number(r.projection_teus) || 0; subT.f_ton +=
// Number(r.projectionTonnage) || 0;
//
// subT.b_20 += Number(r.booking_20ft) || 0; subT.b_40 += Number(r.booking_40ft)
// || 0;
// subT.b_20rf += Number(r.booking_20rf) || 0; subT.b_r40 +=
// Number(r.booking_40rf) || 0;
// subT.b_teu += Number(r.booking_teus) || 0; subT.b_ton +=
// Number(r.bookingTonnage) || 0;
//
// subT.l_20 += Number(r.loading_20ft) || 0; subT.l_40 += Number(r.loading_40ft)
// || 0;
// subT.l_20rf += Number(r.loading_20rf) || 0; subT.l_r40 +=
// Number(r.loading_40rf) || 0;
// subT.l_teu += Number(r.loading_teus) || 0; subT.l_ton +=
// Number(r.loadingTonnage) || 0;
// });
//
// if ($scope.handsonData.length > 0) {
// let lastIdx = $scope.handsonData.length - 1;
// $scope.handsonData[lastIdx].isLastInPol = true;
// $scope.handsonData[lastIdx].polSubTotal = finalizeSubtotalFormulas(subT);
// }
// };

    
    $scope.calculateSubtotals = function() {
        var currentGroup = null;
        var subT = null;

        // 1. Calculate the POL-based Subtotals
        $scope.handsonData.forEach(function(r, index) {
            r.isLastInPol = false; // Reset flag for every row

            let vCode = r.vesselCode || r.vesselName || "";
            let vVoy = r.voyageNo || r.voyageId || "";
            let pol = r.pol || "";
            
            // Define the strict POL boundary
            let groupKey = vCode + "_" + vVoy + "_" + pol;

            // Trigger Subtotal boundaries on POL change
            if (currentGroup !== groupKey) {
                if (index > 0) {
                    $scope.handsonData[index - 1].isLastInPol = true;
                    $scope.handsonData[index - 1].polSubTotal = finalizeSubtotalFormulas(subT);
                }
                currentGroup = groupKey;
                subT = {
                    bsa_teu: 0, bsa_ton: 0, btl_teu: 0, btl_ton: 0,
                    f_20: 0, f_40: 0, f_20rf: 0, f_r40: 0, f_teu: 0, f_ton: 0,
                    b_20: 0, b_40: 0, b_20rf: 0, b_r40: 0, b_teu: 0, b_ton: 0,
                    l_20: 0, l_40: 0, l_20rf: 0, l_r40: 0, l_teu: 0, l_ton: 0
                };
            }

            // Only accumulate grouped headers ONCE per Port
            if (r.showEta) {
                subT.bsa_teu += Number(r.bsa) || 0;
                subT.bsa_ton += Number(r.tonnage) || 0;
                subT.btl_teu += Number(r.btlTeu) || 0;
                subT.btl_ton += Number(r.btlTonnage) || 0;
            }

            // Accumulate row-level data
            subT.f_20 += Number(r.projection_20ft) || 0; subT.f_40 += Number(r.projection_40ft) || 0;
            subT.f_20rf += Number(r.projection_20rf) || 0; subT.f_r40 += Number(r.projection_40rf) || 0;
            subT.f_teu += Number(r.projection_teus) || 0; subT.f_ton += Number(r.projectionTonnage) || 0;

            subT.b_20 += Number(r.booking_20ft) || 0; subT.b_40 += Number(r.booking_40ft) || 0;
            subT.b_20rf += Number(r.booking_20rf) || 0; subT.b_r40 += Number(r.booking_40rf) || 0;
            subT.b_teu += Number(r.booking_teus) || 0; subT.b_ton += Number(r.bookingTonnage) || 0;

            subT.l_20 += Number(r.loading_20ft) || 0; subT.l_40 += Number(r.loading_40ft) || 0;
            subT.l_20rf += Number(r.loading_20rf) || 0; subT.l_r40 += Number(r.loading_40rf) || 0;
            subT.l_teu += Number(r.loading_teus) || 0; subT.l_ton += Number(r.loadingTonnage) || 0;
        });

        // Ensure the very last row in the entire grid gets its subtotal
		// finalized
        if ($scope.handsonData.length > 0) {
            let lastIdx = $scope.handsonData.length - 1;
            $scope.handsonData[lastIdx].isLastInPol = true;
            $scope.handsonData[lastIdx].polSubTotal = finalizeSubtotalFormulas(subT);
        }

        // 2. Calculate the Master Grand Total
        let gT = {
            bsa_teu: 0, bsa_ton: 0, btl_teu: 0, btl_ton: 0,
            f_20: 0, f_40: 0, f_20rf: 0, f_r40: 0, f_teu: 0, f_ton: 0,
            b_20: 0, b_40: 0, b_20rf: 0, b_r40: 0, b_teu: 0, b_ton: 0,
            l_20: 0, l_40: 0, l_20rf: 0, l_r40: 0, l_teu: 0, l_ton: 0
        };

        // Iterate through the array and sum up ONLY the polSubTotals to prevent
		// double-counting
        $scope.handsonData.forEach(function(r) {
            if (r.isLastInPol && r.polSubTotal) {
                gT.bsa_teu += r.polSubTotal.bsa_teu || 0;
                gT.bsa_ton += r.polSubTotal.bsa_ton || 0;
                gT.btl_teu += r.polSubTotal.btl_teu || 0;
                gT.btl_ton += r.polSubTotal.btl_ton || 0;

                gT.f_20 += r.polSubTotal.f_20 || 0; gT.f_40 += r.polSubTotal.f_40 || 0;
                gT.f_20rf += r.polSubTotal.f_20rf || 0; gT.f_r40 += r.polSubTotal.f_r40 || 0;
                gT.f_teu += r.polSubTotal.f_teu || 0; gT.f_ton += r.polSubTotal.f_ton || 0;

                gT.b_20 += r.polSubTotal.b_20 || 0; gT.b_40 += r.polSubTotal.b_40 || 0;
                gT.b_20rf += r.polSubTotal.b_20rf || 0; gT.b_r40 += r.polSubTotal.b_r40 || 0;
                gT.b_teu += r.polSubTotal.b_teu || 0; gT.b_ton += r.polSubTotal.b_ton || 0;

                gT.l_20 += r.polSubTotal.l_20 || 0; gT.l_40 += r.polSubTotal.l_40 || 0;
                gT.l_20rf += r.polSubTotal.l_20rf || 0; gT.l_r40 += r.polSubTotal.l_r40 || 0;
                gT.l_teu += r.polSubTotal.l_teu || 0; gT.l_ton += r.polSubTotal.l_ton || 0;
            }
        });

        // Run the final grand total sums through your formula logic to get
		// percentages and variances
        $scope.grandTotal = finalizeSubtotalFormulas(gT);
    };
    
    function finalizeSubtotalFormulas(sub) {
        // Apply Math.round() so 1.7 becomes 2, and 1.4 becomes 1
        sub.btlVsFore = sub.btl_teu !== 0 ? Math.round((sub.f_teu / (sub.btl_teu * 1.3)) * 100) : 0;
        sub.v1 = Math.round(sub.b_teu - sub.f_teu); 
        sub.v2 = Math.round(sub.l_teu - sub.b_teu); 
        sub.ff_teu = sub.btl_teu !== 0 ? Math.round((sub.l_teu / sub.btl_teu) * 100) : 0;
        sub.ff_ton = sub.btl_ton !== 0 ? Math.round((sub.l_ton / sub.btl_ton) * 100) : 0;
        return sub;
    }

    
    
 // 5. LOAD DATA (ADD MODE)
    $scope.renderVslScheData = function(actionFlag) {
        var voyageIdsStr = ($scope.vesselHeader.voyage || []).join(",");
        $(".LoadingIndicator").show();

        $http.post('btl/Reports/getPerfomancetraker', null, { params: {
            service_code: $scope.vesselHeader.serviceCode,
            vessel_code: $scope.vesselHeader.vesselCode.replace('-', ''),
            voyage: voyageIdsStr, speed: 14, flag: 'H'
        }}).success(function(data) {
            let rawData = (data.actualVoyageScheduleDtlList || []).concat(data.voyageScheduleDtlList || []);
            
            // NEW: Crucial Sorting Step to handle multi-select voyage chaos
            rawData.sort((a, b) => {
                let vCodeA = a.vesselCode || a.vesselName || "";
                let vCodeB = b.vesselCode || b.vesselName || "";
                if (vCodeA !== vCodeB) return vCodeA.localeCompare(vCodeB);

                let voyA = a.voyageNo || a.voyageId || "";
                let voyB = b.voyageNo || b.voyageId || "";
                if (voyA !== voyB) return voyA.localeCompare(voyB);

                let etaA = a.eta || "";
                let etaB = b.eta || "";
                if (etaA !== etaB) return new Date(etaA) - new Date(etaB);

                let polA = a.pol || "";
                let polB = b.pol || "";
                return polA.localeCompare(polB);
            });

            $scope.handsonData = rawData;
            $scope.processRowSpans();
            $(".LoadingIndicator").hide();
        }).error(function() {
            $(".LoadingIndicator").hide(); logger.logError("Failed to fetch data.");
        });
    };


    
 // 6. EDIT API (Fetches existing data for Edit/View Mode)
    $scope.Edit = function(actionFlag) {
        var vCode = $scope.vesselHeader.vesselCode ? $scope.vesselHeader.vesselCode.replace('-', '') : '';
        var sCode = $scope.vesselHeader.serviceCode;
        
        $(".LoadingIndicator").show();
        $http({
            method: 'post',
            url: 'btl/Reports/editPTR', 
            params: {
                service_code: sCode,
                vessel_code: vCode,
                flag: actionFlag,
                voyageId:$scope.voyageId
            }
        }).success(function(data) {
            if (data.instruction) $scope.vesselHeader.instruction = data.instruction;
            if (data.headerBsa) $scope.vesselHeader.headerBsa = data.headerBsa;
            
            let rawData = data.lBtlReports || [];

            // NEW: Crucial Sorting Step for Edit Mode
            rawData.sort((a, b) => {
                let vCodeA = a.vesselCode || a.vesselName || "";
                let vCodeB = b.vesselCode || b.vesselName || "";
                if (vCodeA !== vCodeB) return vCodeA.localeCompare(vCodeB);

                let voyA = a.voyageNo || a.voyageId || "";
                let voyB = b.voyageNo || b.voyageId || "";
                if (voyA !== voyB) return voyA.localeCompare(voyB);

                let etaA = a.eta || "";
                let etaB = b.eta || "";
                if (etaA !== etaB) return new Date(etaA) - new Date(etaB);

                let polA = a.pol || "";
                let polB = b.pol || "";
                return polA.localeCompare(polB);
            });

            $scope.handsonData = rawData;
            $scope.processRowSpans();
            $(".LoadingIndicator").hide();

            if(actionFlag === 'V') {
                $('#save').hide();
            }
        }).error(function() {
            $(".LoadingIndicator").hide();
            logger.logError("Failed to fetch Edit data.");
        });
    };

    $scope.View = function(actionFlag) {
        $scope.Edit(actionFlag); 
    };

    // 7. SAVE DATA
    $scope.saveVoyage = function() {
        if ($scope.vesselHeader.vesselCode === '') { 
            logger.logError("Please Select Vessel Name."); 
            return; 
        }

        var vesselHeaderData = angular.copy($scope.vesselHeader);

        if (Array.isArray(vesselHeaderData.voyage)) {
            vesselHeaderData.voyage = vesselHeaderData.voyage.map(function(item) {
                return Array.isArray(item) ? item[0] : item;
            });
        } else if (vesselHeaderData.voyage) {
            vesselHeaderData.voyage = [vesselHeaderData.voyage];
        }

        if (Array.isArray(vesselHeaderData.vesselCode)) {
            vesselHeaderData.vesselCode = vesselHeaderData.vesselCode[0] || '';
        }
        if (Array.isArray(vesselHeaderData.serviceCode)) {
            vesselHeaderData.serviceCode = vesselHeaderData.serviceCode[0] || '';
        }

        var cleanData = angular.copy($scope.handsonData);
        cleanData.forEach(function(row) {
            delete row.vesselSpan;
            delete row.showVessel;
            delete row.etaSpan;
            delete row.showEta;
            delete row._portGroupRef;
            delete row.isLastInVessel;
            delete row.vesselSubTotal;
        });

        var payload = { 
            lBtlReports: cleanData, 
            vesselDtls: vesselHeaderData 
        };

        var url = ($scope.actionFlag === 'E') 
            ? 'btl/Reports/updatePTR' 
            : 'btl/Reports/saveperfomancetraker';

        $http.post(url, payload).success(function(data) {
            if (data.success) {
                logger.logSuccess("Saved Successfully.");
                $location.path("/dailysalesRpt/salesRptlist");
            } else {
                logger.logError("Record Not Saved: " + data.message);
            }
        }).error(function() {
            logger.logError("Server error occurred.");
        });
    };

    
    $scope.goToAgentForecast = function(row) {
        
        var vsl = row.vesselCode || row.vesselName || $scope.vesselHeader.vesselCode;
        var voy = row.voyageNo || row.voyageId || $scope.vesselHeader.voyage;
        var pol = row.pol;
        var pod = row.destination;
        var fpod = row.fpod;

        // 1. Generate the URL string using $state.href (NOT $state.go)
        var url = $state.href('app.reports.agentForecastHyperEdit', {
            vessel: vsl,
            voyageNo: voy,
            pol: pol,
            pod: pod,
            fpod: fpod,
            flag: 'H' 
        });
        
        // 2. Open the newly generated URL in a new browser tab
        if (url) {
            window.open(url, '_blank');
        } else {
            console.error("Failed to generate URL for routing. Check your UI router state definition.");
        }
    };

    
    $scope.goToBookingDetails = function(row) {
        var vsl = row.vesselCode || row.vesselName || $scope.vesselHeader.vesselCode;
        var voy = row.voyageNo || row.voyageId || $scope.vesselHeader.voyage;
        var pol = row.pol;
        var pod = row.destination;

        $http.get('btl/Reports/getBookingIdByRoute', {
            params: { vessel: vsl, voyage: voy, pol: pol, pod: pod }
        }).success(function(data) {
        	if (data.bookingRequestNo) {

        		var url = $state.href('app.salesmarketing.bookingrequest.viewbook', { 
                    bookingReqId: data.bookingRequestNo,
                    pol: data.pol,
                    pod: data.pod,
                    flag: 'H' 
                });
                window.open(url, '_blank');
            } else {
                logger.logError("No specific booking found for this route.");
            }
        });
    };
    
  
    
//    $scope.goToLoadingDetails = function(row) {
//
//        var vsl = row.vesselCode || row.vesselName || $scope.vesselHeader.vesselCode;
//        var voy = row.voyageNo || row.voyageId || $scope.vesselHeader.voyage;
//
//        var polIso = row.pol;
//        var podIso = row.destination;
//
//        $(".LoadingIndicator").show();
//
//        $http.get('btl/Reports/getPortCodeByIso', {
//            params: {
//                pol: polIso,
//                pod: podIso
//            }
//        }).success(function(portData) {
//
//            $http.get('btl/Reports/getPortSequences', {
//                params: {
//                    voyageId: voy
//                }
//            }).success(function(seqData) {
//
//                $(".LoadingIndicator").hide();
//
//                var polCode = null;
//                var podCode = null;
//
//                angular.forEach(portData.polCodes, function(code) {
//                    if (seqData[code] !== undefined) {
//                        polCode = code;
//                    }
//                });
//
//                angular.forEach(portData.podCodes, function(code) {
//                    if (seqData[code] !== undefined) {
//                        podCode = code;
//                    }
//                });
//
//                if (!polCode || !podCode) {
//                    logger.logError("Matching POL/POD not found in voyage sequence.");
//                    return;
//                }
//
//                var formattedPol = seqData[polCode] + "-" + polCode;
//                var formattedPod = seqData[podCode] + "-" + podCode;
//
//                var url = $state.href(
//                    'app.operations.loading.loadingsummaryHyperlinkview',
//                    {
//                        vessel: vsl,
//                        voyage: voy,
//                        pol: formattedPol,
//                        pod: formattedPod,
//                        flag: 'H'
//                    });
//
//                window.open(url, '_blank');
//
//            }).error(function() {
//                $(".LoadingIndicator").hide();
//                logger.logError("Failed to fetch port sequence.");
//            });
//
//        }).error(function() {
//            $(".LoadingIndicator").hide();
//            logger.logError("Failed to fetch port codes.");
//        });
//    };
    
    
//    $scope.goToLoadingDetails = function(row) {
//
//        var vsl = row.vesselCode || row.vesselName || $scope.vesselHeader.vesselCode;
//        var voy = row.voyageNo || row.voyageId || $scope.vesselHeader.voyage;
//
//        var polIso = row.pol;
//        var podIso = row.destination;
//
//        $(".LoadingIndicator").show();
//
//        $http.get('btl/Reports/getPortCodeByIso', {
//            params: {
//                pol: polIso,
//                pod: podIso
//            }
//        }).success(function(portData) {
//
//            $http.get('btl/Reports/getPortSequences', {
//                params: {
//                    voyageId: voy
//                }
//            }).success(function(seqData) {
//
//                $(".LoadingIndicator").hide();
//
//                var polCandidates = [];
//                var podCandidates = [];
//
//                angular.forEach(portData.polCodes, function (code) {
//                    if (seqData[code] !== undefined) {
//                        polCandidates.push(code);
//                    }
//                });
//
//                angular.forEach(portData.podCodes, function (code) {
//                    if (seqData[code] !== undefined) {
//                        podCandidates.push(code);
//                    }
//                });
//                
//                if (polCandidates.length === 0 || podCandidates.length === 0) {
//                    logger.logError("Matching POL/POD not found in voyage sequence.");
//                    return;
//                }
//                
//                
//                var polCode = null;
//                var podCode = null;
//
//                outerLoop:
//                for (var i = 0; i < polCandidates.length; i++) {
//
//                    for (var j = 0; j < podCandidates.length; j++) {
//
//                        var currentPol = polCandidates[i];
//                        var currentPod = podCandidates[j];
//
//                        if (seqData[currentPol] < seqData[currentPod]) {
//                            polCode = currentPol;
//                            podCode = currentPod;
//                            break outerLoop;
//                        }
//                    }
//                }
//
//                var formattedPol = seqData[polCode] + "-" + polCode;
//                var formattedPod = seqData[podCode] + "-" + podCode;
//
//                var url = $state.href(
//                    'app.operations.loading.loadingsummaryHyperlinkview',
//                    {
//                        vessel: vsl,
//                        voyage: voy,
//                        pol: formattedPol,
//                        pod: formattedPod,
//                        flag: 'H'
//                    });
//
//                window.open(url, '_blank');
//
//            }).error(function() {
//                $(".LoadingIndicator").hide();
//                logger.logError("Failed to fetch port sequence.");
//            });
//
//        }).error(function() {
//            $(".LoadingIndicator").hide();
//            logger.logError("Failed to fetch port codes.");
//        });
//    };
    
    
    $scope.goToLoadingDetails = function (row) {

        var vsl = row.vesselCode || row.vesselName || $scope.vesselHeader.vesselCode;
        var voy = row.voyageNo || row.voyageId || $scope.vesselHeader.voyage;

        var polIso = row.pol;
        var podIso = row.destination;

        $(".LoadingIndicator").show();

        $http.get('btl/Reports/getPortCodeByIso', {
            params: {
                pol: polIso,
                pod: podIso
            }
        }).success(function (portData) {

            $http.get('btl/Reports/getPortSequences', {
                params: {
                    voyageId: voy
                }
            }).success(function (seqData) {

                $(".LoadingIndicator").hide();

                // ****************************************************
                // ***** CHANGED 1 : Build Terminal -> Sequences Map ***
                // ****************************************************

                var terminalSeqMap = {};

                angular.forEach(seqData, function (terminal, sequence) {

                    if (!terminalSeqMap[terminal]) {
                        terminalSeqMap[terminal] = [];
                    }

                    terminalSeqMap[terminal].push(parseInt(sequence));

                });

                // ****************************************************
                // ***** CHANGED 2 : Find candidate terminals *********
                // ****************************************************

                var polCandidates = [];
                var podCandidates = [];

                angular.forEach(portData.polCodes, function (code) {

                    if (terminalSeqMap[code]) {
                        polCandidates.push(code);
                    }

                });

                angular.forEach(portData.podCodes, function (code) {

                    if (terminalSeqMap[code]) {
                        podCandidates.push(code);
                    }

                });

                if (polCandidates.length === 0 || podCandidates.length === 0) {
                    logger.logError("Matching POL/POD not found.");
                    return;
                }

                // ****************************************************
                // ***** CHANGED 3 : Compare every sequence ***********
                // ****************************************************

                var formattedPol = null;
                var formattedPod = null;

                outerLoop:
                for (var i = 0; i < polCandidates.length; i++) {

                    var currentPol = polCandidates[i];
                    var polSeqs = terminalSeqMap[currentPol];

                    for (var j = 0; j < podCandidates.length; j++) {

                        var currentPod = podCandidates[j];
                        var podSeqs = terminalSeqMap[currentPod];

                        for (var p = 0; p < polSeqs.length; p++) {

                            for (var q = 0; q < podSeqs.length; q++) {

                                if (polSeqs[p] < podSeqs[q]) {

                                    formattedPol = polSeqs[p] + "-" + currentPol;
                                    formattedPod = podSeqs[q] + "-" + currentPod;

                                    break outerLoop;

                                }

                            }

                        }

                    }

                }

                // ****************************************************
                // ***** CHANGED 4 : Validate ***********************
                // ****************************************************

                if (!formattedPol || !formattedPod) {
                    logger.logError("No valid POL/POD sequence found.");
                    return;
                }

                var url = $state.href(
                    'app.operations.loading.loadingsummaryHyperlinkview',
                    {
                        vessel: vsl,
                        voyage: voy,
                        pol: formattedPol,
                        pod: formattedPod,
                        flag: 'H'
                    });

                window.open(url, '_blank');

            }).error(function () {
                $(".LoadingIndicator").hide();
                logger.logError("Failed to fetch port sequence.");
            });

        }).error(function () {
            $(".LoadingIndicator").hide();
            logger.logError("Failed to fetch port codes.");
        });

    };
    
    // Bootstrapping Dropdowns & WATCHERS
    $http.get('voyage/scheduleVoyage/getService').success(function(datas) { $scope.serviceList = datas[0] || []; });
    var formCode = $('#form_code_id').val(); 
    
    $scope.$watch('vesselHeader.serviceCode', function(newVal, oldVal) {
        if (newVal) $http.get('btl/Reports/getVessel', { params: {formCode: formCode, sectorId: newVal }}).success(function(datas) { $scope.vesselList = datas.vesselList; });

        // the voyage list depends on the service: reload it, and drop voyages picked under the previous one
        if (newVal && oldVal && newVal !== oldVal && $scope.vesselHeader.vesselCode && !$scope.isEdit && !$scope.isView) {
            $scope.vesselHeader.voyage = [];
            loadVoyages($scope.vesselHeader.vesselCode);
        }
    });

    let isInitialVoyageSet = false;

    function loadVoyages(vesselCode) {
        $http.get('btl/Reports/getVoyageList?vesselCode=' + vesselCode + '&serviceCode=' + $scope.vesselHeader.serviceCode).success(function(datas) {
            $scope.voyageList = (datas.voyageList || []).map(function(item) {
                if (Array.isArray(item.voyage) && item.voyage.length > 0) {
                    item.voyage = item.voyage[0];
                }
                return item;
            });

            if (!isInitialVoyageSet && $state.params.voyage && ($scope.isEdit || $scope.isView)) {
                $scope.vesselHeader.voyage = $state.params.voyage.split(',').map(item => item.trim());
                isInitialVoyageSet = true;
            }

            $timeout(function() {
                $("#voyage").multiselect('rebuild');
                $("#voyage").multiselect('refresh');
            }, 100);
        });
    }

    $scope.$watch('vesselHeader.vesselCode', function(newVal) {
        if (newVal) {
            loadVoyages(newVal);

            if ($scope.actionFlag === 'E') {
                $scope.Edit($scope.actionFlag);
            } else if ($scope.actionFlag === 'V') {
                $scope.View($scope.actionFlag);
            }
        }
    });

    $scope.$watchCollection('vesselHeader.voyage', function(newVal) {
        if (newVal && newVal.length > 0 && !$scope.isEdit && !$scope.isView) {
            $scope.renderVslScheData($scope.actionFlag);
        }
    });
    
    $scope.cancel = function() {
        $location.path("/dailysalesRpt/salesRptlist");
    };
    
    
 // 8. EXPORT TO EXCEL
    $scope.exportExcel = function() {
        if (!$scope.handsonData || $scope.handsonData.length === 0) {
            logger.logError("No data available to export.");
            return;
        }

        var payload = {
            lBtlReports: angular.copy($scope.handsonData),
            vesselDtls: angular.copy($scope.vesselHeader),
            grandTotal: angular.copy($scope.grandTotal)
        };

        $(".LoadingIndicator").show();

        $http.post('btl/Reports/exportPerformanceTrackerExcel', payload)
            .success(function(data) {
                $(".LoadingIndicator").hide();
                if (data.success && data.filePath) {
                    window.location.href = 'assets/excelDocument/' + data.filePath;
                    logger.logSuccess("Excel exported successfully.");
                } else {
                    logger.logError("Failed to generate Excel: " + (data.message || 'Unknown error'));
                }
            })
            .error(function() {
                $(".LoadingIndicator").hide();
                logger.logError("Server error occurred during export.");
            });
    };
    
    
});