'use strict';
app.controller('pdaTariffMasterAddCtrl', function($scope, $http, $state, $timeout, ngDialog, logger) {

    var listState = 'app.finance.controlscreen.tariff.pdatariff';
    var extensions = {
        portTariff : [ 'pdf', 'doc', 'docx', 'xls', 'xlsx' ],
        calcExcel : [ 'xls', 'xlsx' ],
        changes : [ 'pdf', 'doc', 'docx', 'xls', 'xlsx' ]
    };

    $scope.isView = $state.current.name == listState + '.view';
    $scope.isEdit = $state.current.name == listState + '.edit';
    $scope.isLocked = $scope.isView || $scope.isEdit;
    $scope.isSaving = false;
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.costTypeList = [];
    $scope.costTypeOptions = [];
    $scope.currencyList = [];
    $scope.files = {};     // added with +, uploaded by Save / Update
    var excelfile = {};    // chosen in the file box, not yet added
    $scope.costType = {};
    $scope.pda = {
        pdaTariffId : null,
        vesselCode : '',
        portCode : '',
        currencyCode : '',
        terminalCode : '',
        validityFrom : '',
        validityTo : '',
        costDetails : []
    };

    var containsId = function(list, id) {
        return list.some(function(item) {
            return item.id == id;
        });
    };

    var loadRecord = function(pdaTariffId) {
        $http.post('app/pdaTariffMaster/edit', pdaTariffId).success(function(data) {
            if (!data.pdaTariffId) {
                logger.logError(data.message || "Record not found");
                $state.go(listState);
                return;
            }
            angular.forEach(data.costDetails, function(row) {
                row.amount = Number(row.amount).toFixed(2);
            });
            // a saved vessel that is no longer active must still be shown
            if (!containsId($scope.vesselList, data.vesselCode)) {
                $scope.vesselList = $scope.vesselList.concat([ {
                    id : data.vesselCode,
                    text : data.vesselCode + '-' + (data.vesselName || '')
                } ]);
            }
            data.terminalCode = data.terminalCode || '';
            $scope.pda = data;
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    var loadCostTypes = function(callback) {
        $http.get('app/pdaTariffMaster/costType').success(function(data) {
            $scope.costTypeList = data.costTypeList || [];
            $scope.costTypeOptions = $scope.costTypeList.map(function(type) {
                return {id : type.costTypeId, text : type.costTypeName};
            });
            if (callback) {
                callback();
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    $http.get('app/pdaTariffMaster/vessel').success(function(data) {
        $scope.vesselList = data.vesselList || [];
        if ($state.params.pdaTariffId) {
            loadRecord($state.params.pdaTariffId);
        }
    });

    loadCostTypes();

    $http.get('app/pdaTariffMaster/currency').success(function(data) {
        $scope.currencyList = data.currencyList || [];
    });

    // a new PDA starts with one blank row; the user picks the cost types needed
    if (!$state.params.pdaTariffId) {
        $scope.pda.costDetails.push({costTypeId : '', amount : ''});
    }

    $scope.$watch('pda.vesselCode', function(newValue, oldValue) {
        if (newValue === oldValue) {
            return;
        }
        if (oldValue) {
            $scope.pda.portCode = '';
        }
        $scope.portList = [];
        if (!newValue) {
            return;
        }
        $http.get('app/pdaTariffMaster/port?vesselCode=' + encodeURIComponent(newValue)).success(function(data) {
            if (newValue !== $scope.pda.vesselCode) {
                return;
            }
            var ports = data.portList || [];
            var saved = $scope.pda.portCode;
            if (saved && !containsId(ports, saved)) {
                ports = ports.concat([ {id : saved, text : saved} ]);
            }
            $scope.portList = ports;
        });
    });

    $scope.getTotal = function() {
        return $scope.pda.costDetails.reduce(function(total, row) {
            return total + (Number(row.amount) || 0);
        }, 0);
    };

    $scope.addRow = function() {
        $scope.pda.costDetails.push({costTypeId : '', amount : ''});
    };

    $scope.removeRow = function(index) {
        $scope.pda.costDetails.splice(index, 1);
    };

    // ---- cost type popup -------------------------------------------------
    // validation and save problems are shown in a popup the user has to close
    var showAlert = function(message) {
        $scope.alertTitle = /already/i.test(message) ? 'Details Already Exist' : 'Please Check';
        $scope.alertMessage = message;
        ngDialog.open({
            template : 'pdaAlertModal',
            className : 'ngdialog-theme-default pdt-dialog pdt-alert',
            showClose : false,
            scope : $scope
        });
    };

    $scope.openCostType = function() {
        $scope.costType = {costTypeName : '', remarks : '', isActive : 'Y'};
        ngDialog.open({
            template : 'pdaCostTypeModal',
            className : 'ngdialog-theme-default pdt-dialog',
            showClose : false,
            scope : $scope
        });
    };

    $scope.closeCostType = function() {
        ngDialog.close();
    };

    $scope.saveCostType = function() {
        var name = ($scope.costType.costTypeName || '').trim().replace(/\s+/g, ' ').toUpperCase();
        if (!name) {
            showAlert("Cost Type Name is mandatory");
            return;
        }
        if ($scope.costType.saving) {
            return;
        }
        $scope.costType.costTypeName = name;
        $scope.costType.saving = true;
        $http.post('app/pdaTariffMaster/saveCostType', $scope.costType).success(function(data) {
            if (!data.success) {
                $scope.costType.saving = false;
                showAlert(data.message || "Not Saved!");
                return;
            }
            ngDialog.close();
            logger.logSuccess("Cost type saved successfully!");
            loadCostTypes(function() {
                angular.forEach($scope.costTypeList, function(type) {
                    if (type.costTypeName != name) {
                        return;
                    }
                    var blank = $scope.pda.costDetails.filter(function(row) {
                        return !row.costTypeId;
                    })[0];
                    if (blank) {
                        blank.costTypeId = type.costTypeId;
                    } else {
                        $scope.pda.costDetails.push({costTypeId : type.costTypeId, amount : ''});
                    }
                });
            });
        }).error(function() {
            $scope.costType.saving = false;
            showAlert("Not Saved!");
        });
    };

    // ---- attachments -----------------------------------------------------
    // same steps as the Quotation screen: choose, press +, and the file is posted after Save
    $scope.uploadFile = function(element, fileType) {
        excelfile[fileType] = element.files[0];
    };

    $scope.adduploadfiles = function(fileType) {
        var file = excelfile[fileType];
        if (!file) {
            showAlert("Please select the file");
            return;
        }
        if (extensions[fileType].indexOf(file.name.split('.').pop().toLowerCase()) == -1) {
            showAlert("Allowed: " + extensions[fileType].join(', '));
            return;
        }
        $scope.files[fileType] = file;
        $scope.pda[fileType + 'FileName'] = '';    // one file per category, so it replaces the saved one
        delete excelfile[fileType];
        document.getElementById('pdaFile_' + fileType).value = '';
    };

    // nothing changes on the server until Save / Update
    $scope.deleteuploadfiles = function(fileType) {
        $scope.deleteFileName = $scope.files[fileType] ? $scope.files[fileType].name : $scope.pda[fileType + 'FileName'];
        ngDialog.openConfirm({
            template : 'pdaFileDeleteModal',
            scope : $scope
        }).then(function() {
            delete $scope.files[fileType];
            $scope.pda[fileType + 'FileName'] = '';
        });
    };

    var uploadFiles = function(pdaTariffId) {
        var fileTypes = Object.keys($scope.files);
        var pending = fileTypes.length;
        var failed = false;

        var finish = function() {
            if (failed) {
                // the PDA itself is saved; open it so the file can be attached again
                $state.go(listState + '.edit', {pdaTariffId : pdaTariffId}, {reload : true});
            } else {
                logger.logSuccess("Saved successfully!");
                $state.go(listState);
            }
        };

        if (pending == 0) {
            finish();
            return;
        }

        var done = function(result) {
            $timeout(function() {
                if (!result || !result.success) {
                    failed = true;
                    logger.logError((result && result.message) || "File upload failed");
                }
                if (--pending == 0) {
                    finish();
                }
            });
        };

        angular.forEach(fileTypes, function(fileType) {
            var frmData = new FormData();
            frmData.append("file", $scope.files[fileType]);
            frmData.append("pdaTariffId", pdaTariffId);
            frmData.append("fileType", fileType);
            $.ajax({
                type : "POST",
                url : "app/pdaTariffMaster/saveuploadfile",
                data : frmData,
                contentType : false,
                processData : false,
                success : done,
                error : function() {
                    done(null);
                }
            });
        });
    };

    // ---- save ------------------------------------------------------------
    var validate = function() {
        var pda = $scope.pda;
        if (!pda.vesselCode || !pda.portCode) {
            return "Vessel and Port are mandatory";
        }
        if (!pda.validityFrom || !pda.validityTo) {
            return "Enter the validity period";
        }
        // says what was actually in the box, so a wrong date can be seen
        var badDate = [ pda.validityFrom, pda.validityTo ].filter(function(value) {
            return !/^\s*\d{1,2}\/\d{1,2}\/\d{4}\s*$/.test(value);
        })[0];
        if (badDate !== undefined) {
            return "Enter the validity date as dd/mm/yyyy. Found: " + badDate;
        }
        if (!pda.currencyCode) {
            return "Select a currency";
        }
        if (pda.costDetails.length == 0) {
            return "Add at least one cost detail";
        }
        if (Object.keys(excelfile).some(function(fileType) { return excelfile[fileType]; })) {
            return "Press + to add the selected file";
        }
        var used = {};
        for (var i = 0; i < pda.costDetails.length; i++) {
            var row = pda.costDetails[i];
            if (!row.costTypeId) {
                return "Select a cost type in row " + (i + 1);
            }
            if (used[row.costTypeId]) {
                return "Duplicate cost type in row " + (i + 1);
            }
            used[row.costTypeId] = true;
            if (row.amount !== '' && row.amount != null && !/^\d{1,13}(\.\d{1,2})?$/.test(row.amount)) {
                return "Enter a valid amount in row " + (i + 1);
            }
        }
        return null;
    };

    $scope.save = function() {
        if ($scope.isSaving) {
            return;
        }
        var message = validate();
        if (message) {
            showAlert(message);
            return;
        }
        $scope.isSaving = true;
        var data = angular.copy($scope.pda);
        angular.forEach(data.costDetails, function(row) {
            row.amount = row.amount === '' || row.amount == null ? 0 : row.amount;
        });
        $http.post('app/pdaTariffMaster/save', data).success(function(result) {
            if (!result.success) {
                $scope.isSaving = false;
                showAlert(result.message || "Not Saved!");
                return;
            }
            $scope.pda.pdaTariffId = result.pdaTariffId;
            uploadFiles(result.pdaTariffId);
        }).error(function() {
            $scope.isSaving = false;
            showAlert("Not Saved!");
        });
    };

    $scope.cancel = function() {
        $state.go(listState);
    };
});
