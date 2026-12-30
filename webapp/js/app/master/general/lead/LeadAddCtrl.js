'use strict';
app.controller('leadMasterAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,
        sharedProperties, $injector,toaster,$filter,validationService) {
    /*var $validationProvider = $injector.get('$validation');*/
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.isActive = '';
    $scope.isShow = '';
    $scope.active =  false;
    $scope.employeeList = [];
    $scope.portList = [];
    $scope.payerList = [];
    $scope.rowCollection = [];
    $scope.countryList = [];
    $scope.currencyList = [];
    $scope.cityList=[]  ;
    $scope.leadNameList =[];
    $scope.leadShortNameList=[];
    $scope.rowCollectionFollowup=[];
    $scope.referralList=[];
    $scope.isLeadFollowEdit = false;
    $scope.LeadMasterData = {
            leadName : '',
            address : '',
            area : '',
            countryName : '',
            faxNo : '',
            email : '',
            currency : '',
            city : '',
            leadShortName : '',
            address1 : '',
            telexNum : '',
            leadId:'',
            leadStatus:'',
            edit:false
        };
    $scope.status = '';
    var date  = new Date();
    var dateString =  date.getDate() + "/" + date.getMonth()  + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();
    console.log(dateString);
    $scope.CommDetail = {
            leadCommunicate : '',
            leadBound : '',
            subject : '',
            message : '',
            meetCallDate : dateString,
            leadId: '',
            leadCommId : '',
            referral:'',
            nextFollowUpDate:'',
            assignedTo:''
    };
   
    $scope.tabs = [
                   {title:"Lead Detail", active: true},
                   {title:"Communication Log", active:false, disabled: true}
     ];
     
    /**
     * dropdown functionality *******************
     */
    var manager = {id:"Manager", text: "Manager"};
    var media = {id:"Media", text: "Media"};
    
    $scope.getListOfDropdowns = function() {
        $http.get('app/lead/getListOfDropdowns').success(function(data) {
            if (data.success == true) {
                console.log("data.leadShortNameList:::::::::::::::::::");
                console.log(data);
                $scope.leadShortNameList=data.customerNames;
                $scope.countryList=data.countryList;
                $scope.currencyList=data.currencyList;
                $scope.portList = data.portList;
                $scope.payerList = data.payerList;
                $scope.employeeList= data.employeeList;
                $scope.referralList = (data.referralList);
                $scope.referralList.push(manager);
                $scope.referralList.push(media);
                if(!$scope.LeadMasterEditData.conIdEdit){
                    var customer = {
                            email : "",
                            polCode : "",
                            podCode : "",
                            payerCode : "",
                            checked : ""
                        };
                    //$scope.rowCollection=[customer];
                }
            }
        });
        
        var url = 'app/lead/leadList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.leadMastList)) {
                $scope.leadNameList = data.leadMastList;                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getListOfDropdowns();

    /**
     * Auto Suggest Text box for 'Lead Name' field
     */
    
    $scope.fetchSelectedLeadName = function($model,LeadMasterData){
        if($scope.leadNameList.length>0){
            angular.forEach($scope.leadNameList, function(key,index){
                debugger;
                if ($model === key.LeadName){
                    LeadMasterData.leadName = key.LeadName;    
                }else{
                    LeadMasterData.leadName=$model;
                }  
            })
              
            
        }else{
            LeadMasterData.leadName=$model;
        }
        return LeadMasterData.leadName;
      }
    
    /**
     * check Duplicate Name
     */
    $scope.checkUniqueName = function(leadName){
        var screenName= 'leadMaster', fieldName='leadName', isExists=false;
        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+leadName+'&formfield='+fieldName+'&screenName='+screenName,
            data : "",
            async: false,
            contentType: false,
            processData: false,
            success : function(response) {
                if(response)
                    isExists=true;
                else
                    isExists=false;
            }           
        });       
        return isExists;
    }
    
    $scope.referralList = [];
    $scope.referralList.push("Manager");
    $scope.referralList.push("Media");
    
    $scope.addRow = function() {
        var customer = {
                email : "",
                polCode : "",
                podCode : "",
                payerCode : "",
                checked : ""
            };
        $scope.rowCollection.push(customer);
    };

    // Save
   // $scope.checkValid = $validationProvider.checkValid;
    /*$scope.submit = function(leadMasterForm, LeadMasterData, displayedCollection,tabs) {
        LeadMasterData.leadVoyageList=displayedCollection;
       // $validationProvider.validate(leadMasterForm).success($scope.success1).error($scope.error1);
    };*/

    $scope.submit = function(LeadMasterForm,LeadMasterData,displayedCollection,tabs) {
        LeadMasterData.leadVoyageList=displayedCollection;
        if (new validationService().checkFormValidity(LeadMasterForm)) {
            
            $scope.success1(LeadMasterData);                               
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(LeadMasterForm.$validationSummary), 5500, 'trustedHtml');      
        }
    };
    
    $scope.success1 = function(message) {
        if(!$scope.LeadMasterData.edit)
            $scope.Duplicate($scope.LeadMasterData);
        else
            $scope.save($scope.LeadMasterData);
    };
    /*$scope.error1 = function(message) {
        toaster.pop('error', "Please fill the required fields", 
                logger.getErrorHtmlNew(LeadMasterForm.$validationSummary), 5500, 'trustedHtml');
    };*/


    /**
     * save functionality *********************************
     */
    $scope.save = function(LeadMasterData) {
        var tableEnteredData = LeadMasterData;
        $http.post('app/lead/saveLead', tableEnteredData).success(function(result) {
            console.log(result);
            if(result.success){
                if(!$scope.LeadMasterData.edit){
                    $scope.LeadMasterData.leadId = result.leadID;
                    logger.logSuccess("Lead added successfully");
                    $scope.isActive = true;
                    $scope.tabs[1].active = true;
                }else{
                    logger.logSuccess("Lead updated successfully");
                    $scope.isActive = true;
                    $scope.tabs[1].active = true;
                }
               
               //$location.path("/general/lead/viewLead");
            }else{
                logger.logError("Lead not added");
                return false;
            }
        });
    };
    
    $scope.Duplicate = function(LeadMasterData) {
        debugger;
        var isLeadNameExists = $scope.checkUniqueName(LeadMasterData.leadName); 
        if(isLeadNameExists)
            logger.logError("Lead Name Already Exist");
        else{
            $http.post('app/lead/checkLeadExist',LeadMasterData).success(function(result) {
                if(result){
                    logger.logError("Lead Short Name Already Exist");
                }else{
                    console.log(LeadMasterData);
                    $scope.save(LeadMasterData);
                }
            });    
        }        
    };
    
    
    
    $scope.LeadMasterEditData = {
        conIdEdit : false,//
        isEdit : false
    };
    
    
    /**
     * Edit Functionality ***************************************************************
     */
        var leadId = $location.search().leadId;
        if(leadId!=undefined){
            var editUrl = 'app/lead/editLead';
            $http({
                url : editUrl,
                params : {
                    "leadId" : leadId
                },
                method : "GET",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                $scope.LeadMasterData = data;
                $scope.status = $scope.LeadMasterData.leadStatus;
                $scope.rowCollection = $scope.LeadMasterData.leadVoyageList;
                $scope.rowCollectionFollowup = data.leadMasterCommDetails;
                $scope.isActive = true;
                if($scope.rowCollectionFollowup.length > 0){
                    $scope.isShow = true;
                }
                else{
                    $scope.isShow = false;
                }
            })
            $scope.LeadMasterEditData.isEdit = true;
            $scope.LeadMasterEditData.conIdEdit = true;
        }else{
                $scope.LeadMasterEditData.isEdit = false;
                $scope.LeadMasterEditData.conIdEdit = false;
        }


    $scope.checkPOLPODDup = function(customerVoyage) {

        for (var i = 0; i < $scope.rowCollection.length; i++) {
            for (var j = 0; j < $scope.rowCollection.length; j++) {
                console.log($scope.rowCollection[i]);
                if (i != j) {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&
                            $scope.rowCollection[i].polCode == $scope.rowCollection[j].polCode && 
                            $scope.rowCollection[i].podCode == $scope.rowCollection[j].podCode) 
                    {
                        logger.logError("Duplicates Of POL and POD not allowed");
                        $scope.rowCollection[j].podCode = "";
                        return false;
                    }
                } else {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&
                            $scope.rowCollection[i].polCode == $scope.rowCollection[i].podCode) 
                    {
                        logger.logError("Same Of POL and POD not allowed");
                        $scope.rowCollection[i].podCode = "";
                        return false;
                    }
                }

            }
        }
    };

    $scope.deleteAll = function() {
        
        for (var i = 0; i < $scope.rowCollection.length; i++) {
            if ($scope.rowCollection[i].checked) {
                $scope.rowCollection.splice(i, 1);
                i = i-1;
             }
           /* if ($scope.rowCollection.length == 1 && $scope.rowCollection[0].checked) {
                logger.logError("Atleast one POL and POD required");
                return false;
            }*/
        }
        
    };

    $scope.cancel = function() {
        $state.go("app.master.lead.viewLead");
    };
    
    $scope.processLead = function(leadId,statusCode){
        if(statusCode == 0 ){
            $location.url('/controlscreen/customer/add?leadId='+leadId);
        }
        else if(statusCode == 1){
            $scope.LeadMasterData.leadStatus = 1;
            $scope.Duplicate($scope.LeadMasterData);
            $state.go("app.master.lead.viewLead");
        }
        else if(statusCode ==2){
            $scope.LeadMasterData.leadStatus = 2;
            $scope.Duplicate($scope.LeadMasterData);
            $state.go("app.master.lead.viewLead");
        }
    };
    
    $scope.comDetail = function(){
       $scope.CommDetail = {
                leadCommunicate : '',
                leadBound : '',
                subject : '',
                message : '',
                meetCallDate : dateString,
                leadId: '',
                leadCommId : '',
                referral:'',
                nextFollowUpDate:'',
                assignedTo:''
       };
       $scope.isShow = false; 
    };
    $scope.submitDetail = function(CommDetails){
        if(CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0){   
            CommDetails.leadId = $scope.LeadMasterData.leadId;
            if(CommDetails.hasOwnProperty('meetCallDate')){
                // do this   
                var target = angular.element('#meetCallDate').children().contents()[0].value;
                CommDetails.meetCallDate = target;
              }
            if(CommDetails.hasOwnProperty('nextFollowUpDate')){
                var target = angular.element('#nextFollowUpDate').children().contents()[0].value;
                CommDetails.nextFollowUpDate = target;
                
            }
            if(CommDetails.hasOwnProperty('assignedName')){
                      if(CommDetails.assignedName == "")
                                CommDetails.assignedTo =""; 
            }
            if(!$scope.isLeadFollowEdit){
                $http.post('app/lead/saveLeadDetail', CommDetails).success(function(result) {
                    console.log(result);
                    if(result.success){
                        $scope.rowCollectionFollowup = result.leadMasterCommDetails;
                        $scope.isShow = true; 
                        logger.logSuccess("Lead Communication added successfully");
                    }else{
                        $scope.isShow = true; 
                        logger.logError("Lead  not added");
                        return false;
                    }
                }); 
            }
            else{
                $http.post('app/lead/updateLeadDetail', CommDetails).success(function(result) {
                    console.log(result);
                    if(result.success){
                        $scope.rowCollectionFollowup = result.leadMasterCommDetails;
                        $scope.isShow = true; 
                        logger.logSuccess("Lead Communication updated successfully");
                        
                    }else{
                        $scope.isShow = true; 
                        logger.logError("Lead  not updated");
                        return false;
                    }
                });
                $scope.isLeadFollowEdit = false;
            }
            $scope.isShow = true;
            if($scope.status == '')
                {
                $scope.status = 0;
                }
        }
        else if(CommDetails.meetCallDate.length == 0){
          logger.logError("Please Select The Meeting Call Date.");
        }  
        else{
           if(CommDetails.meetCallDate.length > 0){logger.logError("Please Assign a Refferal Name.")}
           else{logger.logError("Please Select The Meeting Call Date and Assign a Refferal Name.")}
        }  

    };
    $scope.cancelLead = function(){
        if($scope.rowCollectionFollowup.length > 0)
            $scope.isShow = true;
        else
            $state.go('app.master.lead.viewLead');
    }
    
    $scope.editFollowRow = function(objLeadItem,$index){
        $scope.isLeadFollowEdit = true;
        angular.copy(objLeadItem,$scope.CommDetail);
        $scope.isShow = false; 
    }
    
    $scope.deleteFollow = function(leadId,index){
        ngDialog.openConfirm().then(function() { 
        var url='app/lead/deleteLeadComm?leadId='+leadId+'&leadCommId='+index;
        $http.get(url).success(function(data){
            if(data.success){
                logger.logSuccess("Lead Communication deleted successfully");
                $scope.rowCollectionFollowup = data.leadMasterCommDetails;
                if(!$scope.rowCollectionFollowup.length > 0)
                    $scope.comDetail(); 
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    }

    
    $scope.formatLabel = function(model) {
        for (var i=0; i< $scope.employeeList.length; i++) {
          if (model === $scope.employeeList[i].text)
          {
              $scope.CommDetail.assignedTo = $scope.employeeList[i].id;    
            return $scope.employeeList[i].text;
          }
        }
      }
    
    $scope.orderByPriority = function (element) {
        var lower_model = $scope.CommDetail.referral.toLowerCase();
        var lower_name = element.name.toLowerCase();

        return lower_name.indexOf(lower_model);
    }
    
    
});

app.filter('concatLeadName', function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.leadName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});