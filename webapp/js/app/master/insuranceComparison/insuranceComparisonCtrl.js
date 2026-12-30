'use strict';

// ================= LIST CONTROLLER =================
app.controller('insuranceComparisonListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $rootScope.icListt = [];

    $scope.add     = function () { $state.go('app.master.insuranceComparison.add'); };
    $scope.editRow = function (id) { $state.go('app.master.insuranceComparison.edit', { comparisonId: id }); };
    $scope.view    = function (id) { $state.go('app.master.insuranceComparison.view', { comparisonId: id }); };

    $scope.getList = function () {
        $http.get('api/insuranceComparison/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.icListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () { logger.logError("Error! Please try again."); });
    };
    $scope.getList();

    $scope.deleteRow = function (id) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/insuranceComparison/delete', id)
                .success(function (data) {
                    if (data === true) { logger.logSuccess("Deleted Successfully"); $state.reload(); }
                    else { logger.logError("Error in Delete"); }
                })
                .error(function () { logger.logError("Error in deleting record!"); });
        });
    };
});


// ================= ADD / EDIT / VIEW CONTROLLER =================
app.controller('insuranceComparisonAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster, ngDialog
) {

    $scope.ic = {
        comparisonId: '', comparisonName: '', comparisonDate: '',
        leftBroker: '', leftInsuranceCompany: '', leftUnderwriter: '', leftIsDirectUnderwriter: false,
        leftHnmRate: null, leftIvRate: null, leftLohRate: null, leftNcbPct: 50,
        leftAddlDisc1: 0, leftAddlDisc2: 0, leftAddlDisc3: 0,
        leftLohDays: 180, leftLohDeductibleDays: 3, leftWarranties: '',
        rightBroker: '', rightInsuranceCompany: '', rightUnderwriter: '', rightIsDirectUnderwriter: false,
        rightHnmRate: null, rightIvRate: null, rightLohRate: null, rightNcbPct: 50,
        rightAddlDisc1: 0, rightAddlDisc2: 0, rightAddlDisc3: 0,
        rightLohDays: 180, rightLohDeductibleDays: 3, rightWarranties: '',
        riskEnabled: false, riskName: '', riskLeftHnmRate: null, riskRightHnmRate: null,
        vessels: [], riskVessels: []
    };

    $scope.totals = {
        leftMonthly: 0, leftYearly: 0,
        rightBefore: 0,        // after NCB only        (Excel Q col)
        rightAfterFleet: 0,    // after Fleet NCB       (Excel R col)
        rightAfter: 0,         // after Client Discount (Excel S col)
        rightYearly: 0,        // monthly × 12          (Excel T col)
        riskLeft: 0, riskRight: 0,
        savingPerMonth: 0, savingPerYear: 0
    };

    // Per-vessel summary rendered at the bottom (mirrors Excel rows 53+).
    //   leftMonthly  = base LEFT monthly  + risk LEFT extra  (if vessel is in risk block)
    //   rightMonthly = final RIGHT monthly + risk RIGHT extra (if vessel is in risk block)
    //   leftRate     = leftMonthly  / (TIV + LOH)   — Excel F55 formula
    //   rightRate    = rightMonthly / (TIV + LOH)   — Excel O55 formula
    $scope.finalSummary = [];
    $scope.finalTotals  = { leftMonthly: 0, leftYearly: 0, rightMonthly: 0, rightYearly: 0 };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.insuranceComparison.view');
    $scope.vendorList = [];
    $scope.vesselList = [];

    $http.get('api/insuranceComparison/vendorDropdown').success(function (d) { $scope.vendorList = d || []; });
    $http.get('api/vesselInsuranceValues/vesselDropdown').success(function (d) { $scope.vesselList = d || []; });

    var comparisonId = $stateParams.comparisonId;
    if (comparisonId) {
        $scope.isEdit = !$scope.isView;
        $http.post('api/insuranceComparison/edit?comparisonId=' + comparisonId).success(function (data) {
            if (data) {
                $scope.ic = data;
                if (!$scope.ic.vessels) $scope.ic.vessels = [];
                if (!$scope.ic.riskVessels) $scope.ic.riskVessels = [];
                // Backfill per-side LOH/day for comparisons saved before this field existed.
                angular.forEach($scope.ic.vessels, function (v) {
                    var lv = Number(v.lohValue) || 0;
                    if (v.lohDayLeft  === null || v.lohDayLeft  === undefined) v.lohDayLeft  = lv / (Number($scope.ic.leftLohDays)  || 180);
                    if (v.lohDayRight === null || v.lohDayRight === undefined) v.lohDayRight = lv / (Number($scope.ic.rightLohDays) || 180);
                });
                $scope.recalc();
            }
        });
    }

    // ------------------------------------------------------------
    // Vessel picker (uses ngDialog)
    // ------------------------------------------------------------
    $scope.pickVessel = function () {
        $scope.picker = { vesselCode: '' };
        ngDialog.open({
            template: 'vessel-picker.html',
            scope: $scope,
            controller: ['$scope', function (dlg) {
                dlg.confirmPick = function () {
                    if (!$scope.picker.vesselCode) return;
                    $http.get('api/vesselInsuranceValues/getByVessel?vesselCode=' +
                              encodeURIComponent($scope.picker.vesselCode))
                        .success(function (info) {
                            if (info && info.vesselCode) {
                                var lv = Number(info.lohValue) || 0;
                                $scope.ic.vessels.push({
                                    vesselCode: info.vesselCode,
                                    vesselName: info.vesselName,
                                    tiv:        Number(info.tiv)      || 0,
                                    hnmValue:   Number(info.hnmValue) || 0,
                                    ivValue:    Number(info.ivValue)  || 0,
                                    lohValue:   lv,
                                    lohDayLeft:  lv / (Number($scope.ic.leftLohDays)  || 180),
                                    lohDayRight: lv / (Number($scope.ic.rightLohDays) || 180),
                                    remarks: ''
                                });
                                $scope.recalc();
                            } else {
                                logger.logError("No vessel values registered for this vessel yet. Add them in the Vessel Values screen.");
                            }
                            dlg.closeThisDialog();
                        });
                };
            }]
        });
    };

    $scope.pickRiskVessel = function () {
        $scope.picker = { vesselCode: '' };
        ngDialog.open({
            template: 'vessel-picker.html',
            scope: $scope,
            controller: ['$scope', function (dlg) {
                dlg.confirmPick = function () {
                    if (!$scope.picker.vesselCode) return;
                    $http.get('api/vesselInsuranceValues/getByVessel?vesselCode=' +
                              encodeURIComponent($scope.picker.vesselCode))
                        .success(function (info) {
                            if (info && info.vesselCode) {
                                $scope.ic.riskVessels.push({
                                    vesselCode: info.vesselCode,
                                    vesselName: info.vesselName,
                                    tiv:        Number(info.tiv)      || 0,
                                    hnmValue:   Number(info.hnmValue) || 0,
                                    ivValue:    Number(info.ivValue)  || 0,
                                    lohValue:   Number(info.lohValue) || 0
                                });
                                $scope.recalc();
                            } else {
                                logger.logError("No vessel values registered for this vessel yet.");
                            }
                            dlg.closeThisDialog();
                        });
                };
            }]
        });
    };

    $scope.removePicked = function () {
        $scope.ic.vessels = ($scope.ic.vessels || []).filter(function (v) { return !v.select; });
        $scope.recalc();
    };
    $scope.removePickedRisk = function () {
        $scope.ic.riskVessels = ($scope.ic.riskVessels || []).filter(function (v) { return !v.select; });
        $scope.recalc();
    };

    // ------------------------------------------------------------
    // Calculation engine — formulas mirror the source Excel EXACTLY.
    //
    //   IMPORTANT: LEFT and RIGHT use STRUCTURALLY different formulas
    //   in the source sheet (different insurers price differently).
    //   Each formula has been verified against the Excel: VIRGO row 38
    //   gives LEFT=15,066 and RIGHT post-disc=13,178.40.
    //
    //   LEFT  (current — H38):
    //     base    = ((H&M + LOH) × HNM_rate + IV × IV_rate) × NCB
    //               NCB applied to the WHOLE base
    //     after   = base × (1 - addl1) × (1 - addl2) × (1 - addl3)
    //
    //   RIGHT (new offer — Q38 → R38 → S38):
    //     base    = (TIV × HNM_rate × NCB) + (LOH × LOH_rate)
    //               NCB applied ONLY to the TIV * HNM part;
    //               LOH × LOH_rate added on top WITHOUT NCB
    //     after   = base × (1 - addl1) × (1 - addl2) × (1 - addl3)
    //
    //   RISK premium block (Gulf-of-Oman style):
    //     LEFT  (H49):  ((H&M + LOH) × Gulf_rate + IV × Gulf_rate/2) × NCB
    //     RIGHT (Q49):  (TIV × Gulf_rate × NCB) + (LOH × LOH_rate)
    //
    //   Rates are entered as PERCENT (0.35 = 0.35%).  pct() divides by 100.
    //   NCB & additional discounts also entered as PERCENT.
    //
    //   Note: right_iv_rate is captured but NOT used in the default RIGHT
    //   formula, because the Excel insurer (Liberty) didn't charge it
    //   separately.  Field is preserved so a future insurer that does
    //   charge IV on the right side can still use it.
    // ------------------------------------------------------------
    function pct(n) { return (Number(n) || 0) / 100; }

    // Per-vessel, per-side LOH value = that vessel's LOH/day for the side × the side's
    // shared days-covered. Falls back to the register's lohValue when no per-day override
    // is set, so freshly-picked vessels AND old saved comparisons stay identical to before.
    function lohLeftVal(v) {
        if (v.lohDayLeft === null || v.lohDayLeft === undefined || v.lohDayLeft === '') return Number(v.lohValue) || 0;
        return (Number(v.lohDayLeft) || 0) * (Number($scope.ic.leftLohDays) || 180);
    }
    function lohRightVal(v) {
        if (v.lohDayRight === null || v.lohDayRight === undefined || v.lohDayRight === '') return Number(v.lohValue) || 0;
        return (Number(v.lohDayRight) || 0) * (Number($scope.ic.rightLohDays) || 180);
    }

    function calcLeftMonthly(v) {
        var hnm = pct($scope.ic.leftHnmRate),
            iv  = pct($scope.ic.leftIvRate),
            ncb = 1 - pct($scope.ic.leftNcbPct);
        return ((v.hnmValue + lohLeftVal(v)) * hnm + v.ivValue * iv) * ncb;
    }
    function calcRightBeforeDisc(v) {
        // Excel Q38: =((L38*$Q$8)*$Q$14)+(O38*$Q$11)
        //   = (TIV × HNM_rate × NCB) + (LOH × LOH_rate)
        // NB the RIGHT structure is genuinely different from LEFT: NCB
        // applies only to the TIV*HNM part, and LOH gets its own rate
        // added on top with NO NCB.  Verified against VIRGO row in sheet.
        var hnm = pct($scope.ic.rightHnmRate),
            loh = pct($scope.ic.rightLohRate),
            ncb = 1 - pct($scope.ic.rightNcbPct);
        return (v.tiv * hnm * ncb) + (lohRightVal(v) * loh);
    }
    function applyAddlDisc(base, d1, d2, d3) {
        var x = base;
        x = x * (1 - pct(d1));
        x = x * (1 - pct(d2));
        x = x * (1 - pct(d3));
        return x;
    }
    function calcRiskLeft(v) {
        var r = pct($scope.ic.riskLeftHnmRate),
            ncb = 1 - pct($scope.ic.leftNcbPct);
        return ((v.hnmValue + v.lohValue) * r + v.ivValue * r / 2) * ncb;
    }
    function calcRiskRight(v) {
        // Excel Q49: =((L49*$Q$33)*$Q$14)+(O49*$Q$11)
        //   = (TIV × Gulf_rate × NCB) + (LOH × LOH_rate)
        // Same structural pattern as the base RIGHT formula above.
        var gulf = pct($scope.ic.riskRightHnmRate),
            loh  = pct($scope.ic.rightLohRate),
            ncb  = 1 - pct($scope.ic.rightNcbPct);
        return (v.tiv * gulf * ncb) + (v.lohValue * loh);
    }

    $scope.recalc = function () {
        var lt = 0, rb = 0, raF = 0, ra = 0;
        angular.forEach($scope.ic.vessels, function (v) {
            // LEFT: NCB applied universally, then optional additional discounts.
            // The Excel had no discounts on LEFT, so by default disc1/2/3=0 -> no effect.
            v.leftMonthlyUsd          = calcLeftMonthly(v);
            v.leftMonthlyUsd          = applyAddlDisc(v.leftMonthlyUsd,
                                            $scope.ic.leftAddlDisc1,
                                            $scope.ic.leftAddlDisc2,
                                            $scope.ic.leftAddlDisc3);
            v.leftYearlyUsd           = v.leftMonthlyUsd * 12;

            // RIGHT — Excel columns Q (base) -> R (Fleet NCB) -> S (Client Disc) -> T (yearly).
            //   v.rightMonthlyBeforeDisc  = Q  =  (TIV × HNM × NCB) + (LOH × LOH_rate)
            //   v.rightAfterFleetNcb      = R  =  Q × (1 − Fleet NCB %)
            //   v.rightAfterClientDisc    = S  =  R × (1 − Client Discount %)
            //   v.rightMonthlyAfterDisc   =      = S × (1 − Other Discount %)   ("Other" is our 3rd layer)
            //   v.rightYearlyUsd          = T  =  monthlyAfterDisc × 12
            v.rightMonthlyBeforeDisc  = calcRightBeforeDisc(v);                                   // Q
            v.rightAfterFleetNcb      = v.rightMonthlyBeforeDisc * (1 - pct($scope.ic.rightAddlDisc1)); // R
            v.rightAfterClientDisc    = v.rightAfterFleetNcb     * (1 - pct($scope.ic.rightAddlDisc2)); // S
            v.rightMonthlyAfterDisc   = v.rightAfterClientDisc   * (1 - pct($scope.ic.rightAddlDisc3));
            v.rightYearlyUsd          = v.rightMonthlyAfterDisc * 12;                              // T

            lt  += v.leftMonthlyUsd;
            rb  += v.rightMonthlyBeforeDisc;
            raF += v.rightAfterFleetNcb;
            ra  += v.rightMonthlyAfterDisc;
        });

        var rl = 0, rr = 0;
        if ($scope.ic.riskEnabled) {
            angular.forEach($scope.ic.riskVessels, function (v) {
                // LEFT risk premium — apply any LEFT additional discounts for symmetry.
                // (Excel demo had none on LEFT so this is a no-op when those fields are 0.)
                v.leftMonthlyUsd  = calcRiskLeft(v);
                v.leftMonthlyUsd  = applyAddlDisc(v.leftMonthlyUsd,
                                        $scope.ic.leftAddlDisc1,
                                        $scope.ic.leftAddlDisc2,
                                        $scope.ic.leftAddlDisc3);
                v.leftYearlyUsd   = v.leftMonthlyUsd * 12;

                // RIGHT risk premium — Excel R49/S49 apply Fleet NCB + Client Discount
                // to the Gulf premium too, so we mirror that here.
                v.rightMonthlyBaseUsd = calcRiskRight(v);                                                  // Q49
                v.rightAfterFleetNcb  = v.rightMonthlyBaseUsd * (1 - pct($scope.ic.rightAddlDisc1));        // R49
                v.rightAfterClientDisc= v.rightAfterFleetNcb  * (1 - pct($scope.ic.rightAddlDisc2));        // S49
                v.rightMonthlyUsd     = v.rightAfterClientDisc * (1 - pct($scope.ic.rightAddlDisc3));
                v.rightYearlyUsd      = v.rightMonthlyUsd * 12;

                rl += v.leftMonthlyUsd;
                rr += v.rightMonthlyUsd;
            });
        }

        $scope.totals.leftMonthly      = lt;
        $scope.totals.leftYearly       = lt * 12;
        $scope.totals.rightBefore      = rb;     // Q column total
        $scope.totals.rightAfterFleet  = raF;    // R column total
        $scope.totals.rightAfter       = ra;     // S column total (also final-after-Other)
        $scope.totals.rightYearly      = ra * 12;
        $scope.totals.riskLeft         = rl;
        $scope.totals.riskRight        = rr;

        var leftAll  = lt + rl;
        var rightAll = ra + rr;
        $scope.totals.savingPerMonth = leftAll - rightAll;
        $scope.totals.savingPerYear  = $scope.totals.savingPerMonth * 12;

        // ----- Final Summary (Excel rows 53+) -----
        // For each vessel in the main table, fold in the risk premium extra
        // (if that vessel is also in the risk block) so the total monthly cost
        // and insurance-rate columns reflect what the vessel actually pays.
        var summary = [];
        var finalLeftTotal = 0, finalRightTotal = 0;
        angular.forEach($scope.ic.vessels, function (v) {
            var riskMatch = ($scope.ic.riskEnabled && $scope.ic.riskVessels)
                ? $scope.ic.riskVessels.filter(function (r) { return r.vesselCode === v.vesselCode; })[0]
                : null;
            var lMo = v.leftMonthlyUsd          + (riskMatch ? (riskMatch.leftMonthlyUsd  || 0) : 0);
            var rMo = v.rightMonthlyAfterDisc   + (riskMatch ? (riskMatch.rightMonthlyUsd || 0) : 0);
            var leftDenom  = (Number(v.tiv) || 0) + lohLeftVal(v);
            var rightDenom = (Number(v.tiv) || 0) + lohRightVal(v);
            summary.push({
                vesselCode:  v.vesselCode,
                vesselName:  v.vesselName,
                leftMonthly:  lMo,
                leftYearly:   lMo * 12,
                leftRate:    leftDenom  > 0 ? (lMo / leftDenom)  * 100 : 0,   // percent
                rightMonthly: rMo,
                rightYearly:  rMo * 12,
                rightRate:   rightDenom > 0 ? (rMo / rightDenom) * 100 : 0
            });
            finalLeftTotal  += lMo;
            finalRightTotal += rMo;
        });
        $scope.finalSummary = summary;
        $scope.finalTotals  = {
            leftMonthly:  finalLeftTotal,
            leftYearly:   finalLeftTotal  * 12,
            rightMonthly: finalRightTotal,
            rightYearly:  finalRightTotal * 12
        };
    };

    // ------------------------------------------------------------
    // Save / Update
    // ------------------------------------------------------------
    $scope.cancel = function () { $state.go('app.master.insuranceComparison.list'); };

    $scope.save = function (form) {
        if (!new validationService().checkFormValidity(form)) {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
            return;
        }
        $scope.recalc();
        $http.post('api/insuranceComparison/insert', $scope.ic).success(function (data) {
            if (data.isSuccess) { logger.logSuccess("Saved Successfully!"); $scope.cancel(); }
            else { logger.logError(data.message); }
        });
    };

    $scope.update = function (form) {
        if (!new validationService().checkFormValidity(form)) {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
            return;
        }
        $scope.recalc();
        $http.post('api/insuranceComparison/update', $scope.ic).success(function (data) {
            if (data.isSuccess) { logger.logSuccess("Updated Successfully!"); $scope.cancel(); }
            else { logger.logError(data.message); }
        });
    };
});
