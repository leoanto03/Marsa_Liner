'use strict';

// ================= ADD / EDIT CONTROLLER =================
app.controller('handOverRequestAddCtrl', function($scope, $timeout, $stateParams, validationService, toaster, $rootScope, $http, logger, $state, ngDialog, $filter) {

    $scope.isEdit = false;
    $scope.handOverRequest = {
        sno: '', horCode:'', preActiveAgent: '', preActivePort: '', preActiveCountry: '',
        activeAgent: '', activePort: '', activeCountry: '', remarks: '', preActiveAgentId: '',
        activeAgentId: '', status: '', approvedRemarks: '', reasonChange: '', files:[]
    };
    $scope.rej = { remarks: '' };

    $scope.portlist = [];
    $scope.countryList = [];
    $scope.preActiveAgentList = [];
    $scope.activeAgentList = [];
    $scope.reasonChangeList = [];
    $scope.files = [];

    var basePath = 'app/legal/handOverRequest/';

    // LOAD DROPDOWNS
    $scope.loadDropdowns = function() {
        $http.get(basePath + 'dropDownList').success(function(data) {
            if (data && data.isSuccess) {
                $scope.preActiveAgentList = data.preActiveAgentList;
                $scope.activeAgentList = data.activeAgentList;
                $scope.countryList = data.countryList;
            }
        });
        $http.post('app/commonUtility/getPorticd').success(function(data) {
            if (data) $scope.portlist = data.lCommonUtilityBean || [];
        });
        $http.get('api/portform/countrylist').success(function(datas) {
            $scope.countryList = datas || [];
        });
        
        $http.get(basePath + 'reasonChange').success(function(data) {
            if (data) $scope.reasonChangeList = data.reasonChangeList;
        });
    };
    $scope.loadDropdowns();

    // WATCHERS FOR AUTO-FILL
    $scope.$watch('handOverRequest.preActiveAgentId', function(nv) {
        if (nv) {
            $http.get(basePath + 'getPreActive?preAgtId=' + nv).success(function(data) {
                $scope.handOverRequest.preActivePort = data.preActivePort;
                $scope.handOverRequest.preActiveCountry = data.preActiveCountry;
            });
        }
    });

//    $scope.$watch('handOverRequest.activeAgentId', function(nv) {
//        if (nv) {
//            $http.get(basePath + 'getActive?agtId=' + nv).success(function(data) {
//                $scope.handOverRequest.activePort = data.activePort;
//                $scope.handOverRequest.activeCountry = data.activeCountry;
//            });
//        }
//    });

$scope.$watch('handOverRequest.activeAgentId', function(nv) {
    if (nv) {
       
        $http.get(basePath + 'getActive?agtId=' + nv).success(function(data) {
           
            $scope.handOverRequest.activePort = data.activePort;
        });
    }
});
//
    // EDIT FETCH
    if ($stateParams.sno) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?sno=' + $stateParams.sno).success(function(result) {
            if (result) $scope.handOverRequest = result;
        });
    }

    // SAVE DIRECT
    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'insert', $scope.handOverRequest).then(function(response) {
                var data = response.data;
                if (data.isSuccess) {
                    $scope.uploadFiles(data.horCode);
                    logger.logSuccess("Saved Successfully!");
                    $scope.cancel();
                } else {
                    logger.logError(data.message);
                }
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    // SAVE AS DRAFT
    $scope.saveDraft = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $scope.handOverRequest.isInHandover = true;
            $scope.handOverRequest.status = 'In Handover';
            
            // Set Text values from Dropdowns
            var preObj = _.find($scope.preActiveAgentList, { id: $scope.handOverRequest.preActiveAgentId });
            if (preObj) $scope.handOverRequest.preActiveAgent = preObj.text;
            
            var actObj = _.find($scope.activeAgentList, { id: $scope.handOverRequest.activeAgentId });
            if (actObj) $scope.handOverRequest.activeAgent = actObj.text;

            $http.post(basePath + 'SaveDraft', $scope.handOverRequest).then(function(response) {
                if (response.data.isSuccess) {
                    $scope.uploadFiles(response.data.horCode);
                    logger.logSuccess("Drafted successfully!");
                    $scope.cancel();
                } else {
                    logger.logError(response.data.message || "Error occurred during Draft save.");
                }
            });
        }
    };

    // UPDATE
    $scope.update = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'update', $scope.handOverRequest).then(function(response) {
                if (response.data.isSuccess) {
                    $scope.uploadFiles(response.data.horCode);
                    logger.logSuccess("Updated Successfully!");
                    $scope.cancel();
                } else {
                    logger.logError(response.data.message || "Error in Update");
                }
            });
        }
    };

    // SUBMIT
    $scope.submit = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'submit', $scope.handOverRequest).then(function(response) {
                if (response.data.isSuccess) {
                    logger.logSuccess("Submit Successfully!");
                    $scope.cancel();
                }
            });
        }
    };

    // FILE UPLOAD LOGIC
    $scope.uploadFiles = function(code) {
        if ($scope.files && $scope.files.length > 0) {
            angular.forEach($scope.files, function(fileItem) {
                var frmData = new FormData();
                frmData.append("file", fileItem);
                frmData.append("partnerCode", code); 
                $.ajax({
                    type: "POST",
                    url: basePath + 'saveuploadfile',
                    data: frmData,
                    contentType: false,
                    processData: false
                });
            });
        }
    };

    $scope.uploadFile = function(element) {
        $scope.$apply(() => $scope.excelfile = element.files[0]);
    };

    $scope.adduploadfiles = function() {
        if (!$scope.excelfile) return logger.logError("Please select the file");
        $scope.files.push($scope.excelfile);
        $scope.handOverRequest.files.push({ filename : $scope.excelfile.name, horCode : '' });
        $scope.excelfile = null;
    };

    $scope.deleteuploadfiles = function(filename) {
        $scope.files = $scope.files.filter(f => f.name !== filename);
        $scope.handOverRequest.files = $scope.handOverRequest.files.filter(f => f.filename !== filename);
    };

    $scope.cancel = () => $state.go('app.master.handOverRequest.list');
    $scope.reset = () => $state.reload();
});

// ================= VIEW / APPROVE CONTROLLER =================
app.controller('handOverRequestViewsCtrl', function($scope, $stateParams, $http, logger, $state, ngDialog) {
    
    $scope.handOverRequest = { files: [] };
    $scope.rej = { remarks: '' };
    var basePath = 'api/legal/handOverRequest/';

    if ($stateParams.sno) {
        $http.get(basePath + 'view?sno=' + $stateParams.sno).success(function(result) {
            if (result) $scope.handOverRequest = result;
        });
    }

    $scope.approve = function() {
        $http.post(basePath + 'approve', $scope.handOverRequest).then(function(response) {
            if (response.data.isSuccess) {
                logger.logSuccess("Approved Successfully!");
                $scope.cancel();
            }
        });
    };

    $scope.openRejectDialog = function() {
        $scope.rej.remarks = ''; 
        ngDialog.open({
            scope: $scope,
            template: 'rejectPopup',
            className: 'ngdialog-theme-plain',
            showClose: true
        });
    };

    $scope.closeReject = () => ngDialog.closeAll();

    $scope.submitReject = function() {
        if (!$scope.rej.remarks) return logger.logError("Rejection remarks are required!");
        
        $scope.handOverRequest.remarks = $scope.rej.remarks; 
        var dataToSend = angular.copy($scope.handOverRequest);
        dataToSend.reasonChangeList = []; 

        $http.post(basePath + 'reject', dataToSend).then(function(response) {
            if (response.data.isSuccess) {
                ngDialog.closeAll();
                logger.logSuccess("Rejected Successfully!");
                $scope.cancel();
            }
        });
    };

    $scope.cancel = () => $state.go('app.master.handOverRequest.list');
});