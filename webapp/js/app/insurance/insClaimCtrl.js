'use strict';
app.controller('insClaimListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster) {

    $scope.clubList = [];
    /*$scope.finYearList = [ {"id" : "2017","text" : "2017"},{"id" : "2016","text" : "2016"},{"id" : "2015","text" : "2015"},{"id" : "2014","text" : "2014"},
                     {"id" : "2013","text" : "2013"},{"id" : "2012","text" : "2012"},{"id" : "2011","text" : "2011"},
                     {"id" : "2010","text" : "2010"}];*/

    $scope.finYearList=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={"id" : i.toString(),"text" : i.toString()};
        $scope.finYearList.push(year);
    }

    $scope.claimVesselList = [];
    $scope.statuslist = [];
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.insClaimsModelData = {
            insClaimRefNo:'',clubCode:'',vesselCode:'',totalLoss:'',clubReimbursement:'', simatechLoss:'', totalEstimation:'',
            claimOutstanding:'', surveyFees:'', incidentDate:'', statusCode:'',claimsDesc:'',remarks:'', finYear:'', claimVessel:'',
            claimstables: []
    };
  
    $scope.isUpdate = false;
    $scope.insClaimBean = {
            insClaimRefId : 0
        };
    

    $scope.add = function() {
        $state.go('app.insurance.claim.add');
    }

    $scope.editRow = function(insClaimRefId) {
      /*  $state.go('app.insurance.claim.edit', {
            insClaimRefId : insClaimRefId
        });*/
        if (!utilsService.isUndefinedOrNull(insClaimRefId)) {
            $scope.insClaimBean = {
                    insClaimRefId : 0
                };
            
            
            $scope.isUpdate = true;
            $scope.getEditData(insClaimRefId);
        }
       
    }

    $scope.deleteRow = function(insClaimRefId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/insclaim/delete/' + insClaimRefId;
            $http.get(myURL).success(function(data) {
                if (data.success) {
                    $scope.displayedCollection.splice(findObjectIndex(insClaimRefId, $scope.displayedCollection, 'insClaimRefId'), 1);
                    logger.logSuccess("Record deleted successfully");
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logError("Error Occurred");
            });
        });
    };
    
    
    /***
     * form
     */
    
    if (!utilsService.isUndefinedOrNull($stateParams.insClaimRefId)) {
        $scope.insClaimBean.insClaimRefId = $stateParams.insClaimRefId;
        $scope.isUpdate = true;
       
    }

    $scope.getData = function() {
        if($scope.insClaimBean.insClaimRefId==0){
            $http.get('app/insclaim/get/' + $scope.insClaimBean.insClaimRefId).success(function(data) {
                if (data.success) {
                    $scope.clubList = data.lClubBean;

                    $scope.statusList = data.lStatusBean;
                    $scope.insClaimBean = data.insClaimBean;
                    //$scope.finYearList = data.insFinYearBean;
                    
                    angular.forEach($scope.finYearList, function(key,index){
                        $scope.currentYear = new Date().getFullYear();
                        if(key.id==$scope.currentYear){
                            $scope.insClaimsModelData.finYear=key.id;
                        }
                    })
                    $scope.getList($scope.insClaimsModelData.finYear);
                }
            }).error(function(data) {
            });
        }
    };

    $scope.getData();
    
    /**
     * fetch Selected Claim Vessel
     */
    $scope.fetchSelectedClaimVessel=function($model,insClaimsModelData){
        if($scope.claimVesselList.length>0){
            angular.forEach($scope.claimVesselList, function(key,index){
                if ($model === key.id){
                    insClaimsModelData.claimVessel = key.id;    
                }else{
                    insClaimsModelData.claimVessel=$model;
                }  
            })
              
            
        }else{
            insClaimsModelData.claimVessel=$model;
        }
        return insClaimsModelData.claimVessel;
      }
    
    $scope.getClaimVesselList = function(){
        $http.get('app/insclaim/getClaimVesselList').success(function(data) {
            if (data.success) {
                $scope.claimVesselList = data.lClaimVesselBean;
            }
        }).error(function(data) {
        });
    }
    $scope.getClaimVesselList();
    /**
     * add Claim Vessel
     */
    $scope.addClaimVessel = function(newClaimVesselValue){
        if(newClaimVesselValue!="" && newClaimVesselValue!=undefined && newClaimVesselValue!=null){
            $http.post('app/insclaim/addClaimVessel?newClaimVesselValue='+newClaimVesselValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Claim Vessel Updated Successfully");
                    $scope.getClaimVesselList();
                    $scope.insClaimsModelData.claimVessel=newClaimVesselValue;
                }else{
                    logger.logError("Claim Vessel Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Claim Vessel..!");
        }
       
    }
    
 /*   
    $scope.$validationOptions = {
            isolatedScope : $scope
        };*/
    
    /** 
     Save and Update Functionality **************************
     */
    $scope.save = function(insClaimForm, insClaimsModelData) {
        if (new validationService().checkFormValidity($scope.insClaimForm)) {
            $http.post('app/insclaim/insert', $scope.insClaimsModelData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Saved successfully");
                    $scope.rowCollection = [];
                    $scope.getList($scope.insClaimsModelData.finYear);
                        $scope.cancel();
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insClaimForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };

    $scope.update = function(insClaimForm, insClaimsModelData) {
        console.log("$scope.insClaimsModelData:::::::::::::;;UPDATE:::::::::::::::::");
        console.log($scope.insClaimsModelData);
        if (new validationService().checkFormValidity($scope.insClaimForm)) {
            $http.post('app/insclaim/update', $scope.insClaimsModelData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Updated successfully");
                    $scope.rowCollection = [];
                    $scope.getList($scope.insClaimsModelData.finYear);
                    
                    $scope.cancel();
                } else {
                    logger.logError("Error.Unable to Update");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to Update");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insClaimForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };
    
    
    /**
     * Edit Functionality
     */
    
    $scope.getEditData = function(insClaimRefId) {
        $http.get('app/insclaim/getEditData?insClaimRefId='+insClaimRefId).success(function(data) {
            if (data.success) {
                console.log(data.insClaimBean);
                $scope.insClaimsModelData = data.insClaimBean;
				$scope.insClaimsModelData.finYear = data.insClaimBean.finYear.toString();
            }
        }).error(function(data) {
        });
    };
    /**
     * get Insurance Claim List ***********************************
     */
    $scope.getList = function(finYear) {
        var url = 'app/insclaim/list?finYear='+finYear;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                //forloop...time to ms
                for(var i =0;i<data.insClaimList.length;i++){
                    var dateSplitted = data.insClaimList[i].incidentDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.insClaimList[i].incidentDate1=ms;
}
                $scope.rowCollection = $scope.rowCollection.concat(data.insClaimList);
                console.log("$scope.rowCollection:::::::::::::::");
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    /**
     * Reset Functionality
     */
    $scope.reset= function(){
        if($scope.isUpdate = false){
            $scope.insClaimsModelData = {
                    insClaimRefNo:'',clubCode:'',vesselCode:'',totalLoss:'',clubReimbursement:'', simatechLoss:'',incidentDate:'',
                    statusCode:'',claimsDesc:'',remarks:'', finYear:''
            };
            $scope.insClaimForm.$setPristine();    
        }       
    }
    $scope.cancel= function(){
        //$state.go('app.insurance.claim.list');
        $scope.insClaimsModelData = {
                insClaimRefNo:'',clubCode:'',vesselCode:'',totalLoss:'',clubReimbursement:'', simatechLoss:'',incidentDate:'',
                statusCode:'',claimsDesc:'',remarks:'', finYear:''
        };
        angular.copy($scope.insClaimsModelData);
        $scope.insClaimForm.$setPristine();
        $scope.isUpdate = false;
    }
   
});
