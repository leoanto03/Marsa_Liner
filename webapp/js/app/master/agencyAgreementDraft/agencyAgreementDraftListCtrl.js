
'use strict';
app.controller('agencyAgreementDraftListCtrl', function($scope, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $filter) {
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.agentList = [];
    $scope.isView = false; // 

    $scope.translo = {
    agent: '',
    disDate: '',
    regOffice: '',
    incorporatedIn: '',
    agentActivities: '',
    localCurrency: '',
    principalActivities: '',
    containerDamage: '',
    inlandPorts: '',
    contactPerson: '',
    designation: '',
    email: '',
    phone: '',
    address: '',
    importCommission: '',
    exportCommission: '',
    crossTrade: '',
    transshipment: '',
    demurrageCommission: '',
            disDateNew: '', 

    reducedDetentionCommission: '',
    agencyFee: '', ladenExports: '', ladenImports: '', emptyExports: '',
    emptyImports: '', agencyCommunication: '', conveyance: '', serviceCharge: ''
};





    var agentAgreementId = $stateParams.agentAgreementId;

    // Check if current state is 'view'
    if ($state.current.name.includes(".view")) {
        $scope.isView = true;
    } else if (agentAgreementId) {
        $scope.isEdit = true;
    }

    // --- 2. FETCH DATA FOR EDIT / VIEW ---
    if (agentAgreementId) {
        $http.post(basePath + 'editNVO?agentAgreementId=' + agentAgreementId).success(function(result) {
            if (result) {
                angular.extend($scope.translo, result);
                
                // Date Handling
                if (result.disDate) {
                    $scope.translo.disDate = new Date(result.disDate);
                    
                    if(!result.disDateNew) {
                        $scope.translo.disDateNew = $filter('date')($scope.translo.disDate, "dd/MM/yyyy");
                    }
                }
            }
        });
    }
    var basePath = 'app/agencyAgreement/';

    $scope.getList = function() {
        $http.get(basePath + 'agencyAgreementlistNVO').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error fetching list");
        });
    };
    
    
    $scope.getList();




$scope.getagentList = function() {
    $http.get('app/agencyAgreement/getAgentList').success(function(response) {
        $scope.agentList = response;
        
       
        if ($stateParams.agentAgreementId) {
            $scope.fetchEditData($stateParams.agentAgreementId);
        }
    });
};
$scope.getagentList();

// 2. Edit Data 
$scope.fetchEditData = function(agentAgreementId) {
    $scope.isEdit = true;
    $http.post(basePath + 'editNVO?agentAgreementId=' + agentAgreementId).success(function (result) {
        if (result) {
            angular.extend($scope.translo, result);
            // Date mapping
            $scope.translo.disDate = result.disDate ? new Date(result.disDate) : null;
            
           
            console.log("Selected Agent ID from DB: ", result.agent);
        }
    });
};
    // NAVIGATION
    $scope.add = function() { $state.go('app.master.agencyAgreementDraft.add'); }; 
    $scope.cancel = function() { $state.go('app.master.agencyAgreementDraft.list'); };
    $scope.view = function(id) { $state.go('app.master.agencyAgreementDraft.view', { agentAgreementId: id }); };

    // EDIT FETCH
    var agentAgreementId = $stateParams.agentAgreementId;
    $scope.isEdit = false;
  
    if (agentAgreementId) {
        $scope.isEdit = true;
        $http.post(basePath + 'editNVO?agentAgreementId=' + agentAgreementId).success(function (result) {
            if (result) {
                angular.extend($scope.translo, result);
                $scope.translo.disDate = result.disDate ? new Date(result.disDate) : null;
            }
        });
    }

    $scope.agencyAgreementSave = function() {
        if ($scope.translo.agent && $scope.translo.disDate) {
            var saveData = angular.copy($scope.translo);
            saveData.disDate = $filter('date')($scope.translo.disDate, "dd/MM/yyyy");
            $http.post(basePath + 'agencyAgreementSaveNVO', saveData).success(function(response) {
                if(response.success) {
                    logger.logSuccess("Saved successfully!");
                    $scope.cancel();
                }
            });
        } else {
            logger.logError("Please fill Agent and Date");
        }
    };



$scope.update = function() {
    // Validity check
    if ($scope.translo.agent && $scope.translo.disDate) {
        
        var updateData = angular.copy($scope.translo);
        
        
        if (updateData.disDate instanceof Date) {
            updateData.disDate = $filter('date')(updateData.disDate, "yyyy-MM-dd");
        }

        $http.post(basePath + 'updateNVO', updateData).success(function(response) {
            if (response.success) {
                logger.logSuccess("Updated Successfully!");
                $scope.cancel(); // 
            } else {
                logger.logError("Update Failed! Check Backend Logs.");
            }
        }).error(function() {
            logger.logError("Server Error during update.");
        });
    } else {
        logger.logError("Please fill required fields.");
    }
};

    $scope.editRow = function(id) {
        $state.go('app.master.agencyAgreementDraft.edit', { agentAgreementId: id });
    };



$scope.deleteRow = function(id) {
    // 
    console.log("Delete panna pora ID: ", id); 

    if (id) {
        ngDialog.openConfirm().then(function() {
            // 
            $http.get(basePath + 'deleteNVO?agentAgreementId=' + id).success(function(result) {
                if (result == true || result == "true") {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList(); // 
                } else {
                    logger.logError("Error in Delete: Row not found or constraint issue.");
                }
            }).error(function() {
                logger.logError("Server Error Please Try Again");
            });
        });
    } else {
        logger.logError("Invalid ID for deletion");
    }
};
    $scope.agencyAgreementDraftPDF = function(agentNumber) {
        $scope.translo.agentNumber = agentNumber;
        $http.post(basePath + 'agencyAgreementdraftPDF', $scope.translo).success(function(response) {
            if(response.success) {
                logger.logSuccess("Exported successfully!");
                setTimeout(function () {
                    document.getElementById("agencyAgreementdraftPDF").click();
                }, 200);
            }
        });
    };

    // ---- Signed copies / addendums (MULTIPLE upload + consolidated view) ----
    $scope.signedDocs = [];
    $scope.signedAgreementId = null;

    $scope.uploadSigned = function(el, id) {
        var file = el.files[0];
        if (!file) { return; }
        var fd = new FormData();
        fd.append('file', file);
        fd.append('agentAgreementId', id);
        $http.post(basePath + 'uploadAddendum', fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
            .then(function(res) {
                if (res.data && res.data.success) {
                    logger.logSuccess('Signed copy uploaded');
                    if ($scope.signedAgreementId == id) { $scope.loadSigned(id); }
                } else {
                    logger.logError((res.data && res.data.message) || 'Upload failed');
                }
            });
        el.value = null;
    };

    $scope.loadSigned = function(id) {
        $http.get(basePath + 'getAddendums?agentAgreementId=' + id).success(function(data) {
            $scope.signedDocs = data || [];
        });
    };

    $scope.viewSigned = function(id) {
        $scope.signedAgreementId = id;
        $scope.signedDocs = [];
        $scope.loadSigned(id);
        ngDialog.open({ template: 'agencySignedDialog', scope: $scope, className: 'ngdialog-theme-default', width: 640 });
    };

    $scope.openSignedFile = function(path) {
        if (path) { window.open('filePath/' + path, '_blank'); }
    };

    $scope.deleteSignedDoc = function(addendumId) {
        $http.post(basePath + 'deleteAddendum?addendumId=' + addendumId).success(function(ok) {
            if (ok) { logger.logSuccess('Removed'); $scope.loadSigned($scope.signedAgreementId); }
            else { logger.logError('Delete failed'); }
        });
    };
});
