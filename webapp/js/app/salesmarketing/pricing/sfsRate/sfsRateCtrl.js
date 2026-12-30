'use strict';

/*
 * SFS Rate (F3895) -- customer-wise minimum rate filing.
 *
 * Same shape as the MRG screen (POL/POD + validity + a surcharge x container
 * grid per port pair) with a Customer on the header. The rates filed here are
 * the floor the Customer Rate Request screens check against.
 */

// ============================== LIST CONTROLLER ==============================
app.controller('sfsRateListCtrl', function($scope, $rootScope, $http, $state, $timeout, logger, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.portList = [];
    $scope.mloList = [];
    $scope.sectorList = [];
    $scope.search = {};

    $scope.loadMaster = function() {
        $http.get('app/sfsRate/masterData').success(function(data) {
            if (data && data.success) {
                $scope.portList = data.lPortList || [];
                $scope.mloList = data.lMloList || [];
                $scope.sectorList = data.lSectorList || [];
            }
        }).error(function() {
            logger.logError("Unable to load the master data.");
        });
    };

    $scope.getList = function() {
        $http.post('app/sfsRate/list', $scope.search).success(function(data) {
            $scope.rowCollection = (data && data.lSfsRateBean) || [];
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function() {
            logger.logError("Unable to load the SFS rate list.");
        });
    };

    $scope.searchList = function() {
        $scope.search.validOn = $("#searchValidOn").val();
        $scope.getList();
    };

    $scope.clearSearch = function() {
        $scope.search = {};
        $("#searchValidOn").val('');
        $scope.getList();
    };

    $scope.add = function() {
        $state.go('app.salesmarketing.pricing.sfsRate-add');
    };

    $scope.editRow = function(sfsNo) {
        $state.go('app.salesmarketing.pricing.sfsRate-edit', { sfsNo: sfsNo });
    };

    $scope.view = function(sfsNo) {
        $state.go('app.salesmarketing.pricing.sfsRate-view', { sfsNo: sfsNo });
    };

    $scope.deleteRow = function(sfsNo) {
        ngDialog.openConfirm().then(function() {
            $http.get('app/sfsRate/delete?sfsNo=' + sfsNo).success(function(data) {
                if (data && data.success) {
                    logger.logSuccess(data.message || "Deleted successfully.");
                    $scope.getList();
                } else {
                    logger.logError((data && data.message) || "Unable to delete.");
                }
            }).error(function() {
                logger.logError("Unable to delete.");
            });
        });
    };

    /* ------------------------------------------------------------- upload */

    // Bound to the upload button rendered by panel-header.jsp when the login
    // carries the UPLOAD right.
    $scope.fileUpload = function() {
        $scope.uploadErrors = [];
        ngDialog.close();
        ngDialog.open({
            template: 'sfsRateFileUpload',
            scope: $scope
        });
    };

    $rootScope.pickSfsRateFile = function(element) {
        $scope.excelfile = element.files[0];
    };

    $rootScope.uploadSfsRateFile = function() {
        var excelfile = $scope.excelfile;
        if (!excelfile) {
            logger.logError("Please choose a file first.");
            return;
        }

        var name = excelfile.name || '';
        var ext = name.substring(name.lastIndexOf(".") + 1).toUpperCase();
        if (ext !== "XLS" && ext !== "XLSX" && ext !== "XLSM") {
            logger.logError("Not a valid file format. Upload an .xls or .xlsx file.");
            return;
        }

        ngDialog.close();
        var frmData = new FormData();
        frmData.append("file", excelfile);
        $('.LoadingIndicator').show();

        $.ajax({
            type: "POST",
            url: "app/sfsRate/uploadfile",
            data: frmData,
            contentType: false,
            processData: false,
            success: function(result) {
                $('.LoadingIndicator').hide();
                $scope.$apply(function() {
                    $scope.excelfile = null;
                    if (result && result.success) {
                        $scope.uploadErrors = [];
                        logger.logSuccess(result.message || "Uploaded successfully.");
                        $scope.getList();
                    } else {
                        // Every problem at once, so the file is fixed in one pass.
                        $scope.uploadErrors = (result && result.lUploadError) || [];
                        logger.logError((result && result.message) || "The file was not uploaded.");
                        if ($scope.uploadErrors.length) {
                            ngDialog.open({
                                template: 'sfsRateUploadErrors',
                                scope: $scope
                            });
                        }
                    }
                });
            },
            error: function() {
                $('.LoadingIndicator').hide();
                $scope.$apply(function() {
                    logger.logError("The file could not be uploaded. Please try again.");
                });
            }
        });
    };

    $timeout(function() {
        $('#searchValidOnDate').datetimepicker({
            format: 'DD/MM/YYYY',
            pickTime: false,
            minDate: "01/01/2015"
        });
    }, 200);

    $scope.loadMaster();
    $scope.getList();
});


// ========================= ADD / EDIT / VIEW CONTROLLER ======================
app.controller('sfsRateAddCtrl', function($scope, $rootScope, $http, $state, $stateParams, $timeout,
        logger, toaster, validationService) {

    $scope.portList = [];
    $scope.mloList = [];
    $scope.sectorList = [];
    $scope.surchargeList = [];
    $scope.addindex = -1;

    $scope.edit = angular.isDefined($stateParams.sfsNo) && $stateParams.sfsNo !== null && $stateParams.sfsNo !== '';
    $scope.readOnly = ($state.current.name === 'app.salesmarketing.pricing.sfsRate-view');

    $scope.sfsRate = {
        sfsNo: '',
        mloCode: '',
        portPairs: []
    };

    /* ------------------------------------------------------------- master */

    $scope.loadMaster = function(afterLoad) {
        $http.get('app/sfsRate/masterData').success(function(data) {
            if (data && data.success) {
                $scope.portList = data.lPortList || [];
                $scope.mloList = data.lMloList || [];
                $scope.sectorList = data.lSectorList || [];
                $scope.surchargeList = data.lSurcharge || [];
            }
            if (afterLoad) {
                afterLoad();
            }
        }).error(function() {
            logger.logError("Unable to load the master data.");
        });
    };

    /* --------------------------------------------------------------- rows */

    $scope.blankRow = function() {
        return {
            pol: '',
            pod: '',
            // blank = the floor applies on any sector
            sector: '',
            validFrom: '',
            validTill: '',
            remarks: '',
            select: false,
            handson: []
        };
    };

    $scope.addRow = function() {
        $scope.sfsRate.portPairs.push($scope.blankRow());
        var index = $scope.sfsRate.portPairs.length - 1;
        $timeout(function() {
            $scope.initGrid(index);
            $scope.initDatePickers(index);
        }, 100);
    };

    $scope.removeRow = function() {
        var kept = [];
        angular.forEach($scope.sfsRate.portPairs, function(row) {
            if (!row.select) {
                kept.push(row);
            }
        });
        if (kept.length === $scope.sfsRate.portPairs.length) {
            logger.logError("Please tick the row(s) to remove.");
            return;
        }
        $scope.sfsRate.portPairs = kept;
        $scope.addindex = -1;
        $timeout(function() {
            angular.forEach($scope.sfsRate.portPairs, function(row, index) {
                $scope.initGrid(index, row.handson);
                $scope.initDatePickers(index);
            });
        }, 100);
    };

    $scope.showCharges = function(index) {
        var visible = $("#handsondiv" + index).css("display");
        if (visible === 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else {
            $("#handsondiv" + index).css("display", "none");
            $scope.addindex = -1;
        }
    };

    /* --------------------------------------------------------------- grid */

    $scope.initGrid = function(index, data) {
        var gridData = data && data.length ? data : [];

        $("#handson" + index).handsontable({
            data: gridData,
            fillHandle: false,
            minSpareRows: $scope.readOnly ? 0 : 1,
            readOnly: $scope.readOnly,
            contextMenu: !$scope.readOnly,
            colHeaders: ["TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL"],
            colWidths: [200, 60, 60, 60, 60, 60, 60, 80],
            columns: [{
                "data": "Type",
                "type": 'autocomplete',
                "source": $scope.surchargeList,
                "strict": false
            }, {
                "data": "M20",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "M40",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "M45",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "D20",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "D40",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "D45",
                "format": "0.000",
                "type": "numeric"
            }, {
                "data": "nilvalues",
                "type": 'autocomplete',
                "source": ["NIL"],
                "strict": false
            }],
            autoWrapRow: true,

            afterChange: function(changes, source) {
                if (source === 'convert' || changes === null || $scope.readOnly) {
                    return;
                }
                var rowNum = changes[0][0];
                var columnHeader = changes[0][1];
                var oldValue = changes[0][2];
                var newValue = changes[0][3];

                if (columnHeader === 'Type' && changes.length === 1 && newValue !== oldValue) {
                    if (newValue === '' || newValue === null || newValue === 'null') {
                        $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rowNum));
                        return;
                    }

                    var known = false;
                    angular.forEach($scope.surchargeList, function(surcharge) {
                        if (surcharge && surcharge.trim() === String(newValue).trim()) {
                            known = true;
                        }
                    });
                    if (!known) {
                        $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rowNum));
                        logger.logError(newValue + " surcharge not present in system");
                        return;
                    }

                    var rows = $("#handson" + index).handsontable('getData');
                    var duplicate = false;
                    angular.forEach(rows, function(gridRow, i) {
                        if (i !== rowNum && gridRow.Type === newValue) {
                            duplicate = true;
                        }
                    });
                    if (duplicate) {
                        $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rowNum));
                        logger.logError(newValue + " already exists");
                        return;
                    }

                    for (var c = 1; c <= 6; c++) {
                        $("#handson" + index).handsontable("setDataAtCell", rowNum, c, 0, 'convert');
                    }
                }

                // 40' and 45' default to twice the 20' rate, same as MRG.
                if (columnHeader === "M20") {
                    $("#handson" + index).handsontable("setDataAtCell", rowNum, 2, 2 * newValue, 'convert');
                    $("#handson" + index).handsontable("setDataAtCell", rowNum, 3, 2 * newValue, 'convert');
                }
                if (columnHeader === "D20") {
                    $("#handson" + index).handsontable("setDataAtCell", rowNum, 5, 2 * newValue, 'convert');
                    $("#handson" + index).handsontable("setDataAtCell", rowNum, 6, 2 * newValue, 'convert');
                }
            }
        });
    };

    $scope.initDatePickers = function(index) {
        $('#validFromDate' + index).datetimepicker({
            format: 'DD/MM/YYYY',
            pickTime: false,
            minDate: "01/01/2015"
        }).on("dp.change", function(e) {
            $scope.sfsRate.portPairs[index].validFrom = $("#validFrom" + index).val();
            $scope.$applyAsync();
        });

        $('#validTillDate' + index).datetimepicker({
            format: 'DD/MM/YYYY',
            pickTime: false,
            minDate: "01/01/2015"
        }).on("dp.change", function(e) {
            var from = $("#validFrom" + index).val();
            if (from) {
                var parts = from.split("/");
                var fromDate = new Date(parts[2], parts[1] - 1, parts[0]);
                if (e.date._d < fromDate) {
                    logger.logError("Please select Valid Till greater than Valid From");
                    $("#validTill" + index).val('');
                    return;
                }
            }
            $scope.sfsRate.portPairs[index].validTill = $("#validTill" + index).val();
            $scope.$applyAsync();
        });
    };

    /* --------------------------------------------------------------- load */

    $scope.loadSfsRate = function() {
        $http.get('app/sfsRate/view?sfsNo=' + $stateParams.sfsNo).success(function(data) {
            if (!data || !data.success || !data.lSfsRateBean || !data.lSfsRateBean.length) {
                logger.logError((data && data.message) || "Unable to load the SFS rate.");
                return;
            }
            $scope.sfsRate = data.lSfsRateBean[0];
            if (!$scope.sfsRate.portPairs) {
                $scope.sfsRate.portPairs = [];
            }
            $timeout(function() {
                angular.forEach($scope.sfsRate.portPairs, function(row, index) {
                    $scope.initGrid(index, row.handson);
                    if (!$scope.readOnly) {
                        $scope.initDatePickers(index);
                    }
                });
            }, 200);
        }).error(function() {
            logger.logError("Unable to load the SFS rate.");
        });
    };

    /* --------------------------------------------------------------- save */

    /** Pulls the current grid contents back onto each port-pair row. */
    function collectGrids() {
        angular.forEach($scope.sfsRate.portPairs, function(row, index) {
            var rows = $("#handson" + index).handsontable('getData') || [];
            var filled = [];
            angular.forEach(rows, function(gridRow) {
                if (gridRow && gridRow.Type) {
                    filled.push(gridRow);
                }
            });
            row.handson = filled;
            row.validFrom = $("#validFrom" + index).val() || row.validFrom;
            row.validTill = $("#validTill" + index).val() || row.validTill;
        });
    }

    function validate() {
        if (!$scope.sfsRate.mloCode) {
            logger.logError("Please select the Customer.");
            return false;
        }
        if (!$scope.sfsRate.portPairs.length) {
            logger.logError("Please add at least one POL / POD row.");
            return false;
        }
        var valid = true;
        angular.forEach($scope.sfsRate.portPairs, function(row, index) {
            if (!row.pol || !row.pod || !row.validFrom || !row.validTill) {
                logger.logError("Row " + (index + 1) + ": POL, POD, Valid From and Valid Till are mandatory.");
                valid = false;
            } else if (!row.handson.length) {
                logger.logError("Row " + (index + 1) + ": please enter at least one charge.");
                valid = false;
            }
        });
        return valid;
    }

    $scope.submit = function(sfsRateForm) {
        collectGrids();
        if (!validate()) {
            return;
        }
        if (!new validationService().checkFormValidity(sfsRateForm)) {
            toaster.pop('error', "Please fill the required fields",
                logger.getErrorHtmlNew(sfsRateForm.$validationSummary), 10000, 'trustedHtml');
            return;
        }
        $http.post('app/sfsRate/save', $scope.sfsRate).success(function(data) {
            if (data && data.success) {
                logger.logSuccess(data.message || "Saved successfully.");
                $scope.cancel();
            } else {
                logger.logError((data && data.message) || "Unable to save.");
            }
        }).error(function() {
            logger.logError("Unable to save the SFS rate.");
        });
    };

    $scope.submitUpdate = function(sfsRateForm) {
        collectGrids();
        if (!validate()) {
            return;
        }
        if (!new validationService().checkFormValidity(sfsRateForm)) {
            toaster.pop('error', "Please fill the required fields",
                logger.getErrorHtmlNew(sfsRateForm.$validationSummary), 10000, 'trustedHtml');
            return;
        }
        $http.post('app/sfsRate/update', $scope.sfsRate).success(function(data) {
            if (data && data.success) {
                logger.logSuccess(data.message || "Updated successfully.");
                $scope.cancel();
            } else {
                logger.logError((data && data.message) || "Unable to update.");
            }
        }).error(function() {
            logger.logError("Unable to update the SFS rate.");
        });
    };

    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.sfsRate');
    };

    /* --------------------------------------------------------------- init */

    $scope.loadMaster(function() {
        if ($scope.edit || $scope.readOnly) {
            $scope.loadSfsRate();
        } else {
            $scope.addRow();
        }
    });
});
