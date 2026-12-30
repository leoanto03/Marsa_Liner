/**
 * List page
 */
app.controller('jvtypeDefnListctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$state,$controller) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.isUpload = true;
    $scope.isDelete=true;
    $scope.getJVAccountList = function(limit, offset) {
        var url = 'app/jvType/jvTypeDefnlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lJvTypeDefnList);
                console.log($scope.rowCollection);
            }else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    };
    $scope.getJVAccountList();
    $scope.add = function() {
        $state.go('app.finance.transaction.jvaccounts.jvtypedefn.add');
    };
   
   
   $scope.editRowBtn=function(jvTypeDefnCode){
       $location.url("/transaction/jvaccounts/jvtypedefn/edit?jvTypeDefnCode="+jvTypeDefnCode);
   }
    
   $scope.deleteRow = function(jvTypeDefnCode,$index) {
       ngDialog.close();
       ngDialog.open({
           template : 'JVTypeDefnDeleteModal',
           scope :$scope,
           controller: $controller('jvtypeDefnctrlDelete', {
               $scope: $scope,
               jvTypeDefnCode: jvTypeDefnCode
           })
       });
      
  };
   
    
});

app.controller('jvtypeDefnctrlDelete', function($scope, $http,ngDialog,logger,$location,jvTypeDefnCode) {
    $scope.DeleteConfirm = function(){
        $http.get('app/jvType/deleteJvTypeDefn?jvTypeDefnCode='+jvTypeDefnCode).success(function(data) {
            if (data) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.jvTypeDefnCode !== jvTypeDefnCode;
                });
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    
    $scope.closeJVAccountDialog = function() {
        ngDialog.close();
     };
});
app.controller('jvtypeDefnAddctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, 
        $modal, utilsService,$state,$controller,$timeout,$compile,validationService,toaster, $stateParams) {
    $scope.jvTypeData={
            jvTypeCode:'',
            jvTypeName:'',
            validFromDate:'',
            validToDate:'',
            jvPartner:[],
            jvService:[],
            serviceCode:'',
            jvSharePercent:[],
            jvTypeDtl:[]
    }
    $scope.jvAgreementModelPercentData={
            percentageOfShare:''
    }
    $scope.edit =false;
    
    $('#jv_validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    }).on("dp.change", function(e) {
        $scope.jvTypeData.validFromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());      
        
    })
    $('#jv_validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    }).on("dp.change", function(e) {       
        $scope.jvTypeData.validToDate =  $scope.returnEmptyForUndefined($("#txtToDate").val());        
    })
    
    $scope.compareDate = function(validFromDate,validToDate) {
        debugger;
        var isValidDate = false;
        var fromDD = validFromDate.substring(0, 2);
        var fromMonth = validFromDate.substring(3, 5);
        var fromYear = validFromDate.substring(6, 10);
        
        var toDD = validToDate.substring(0, 2);
        var toMonth = validToDate.substring(3, 5);
        var toYear = validToDate.substring(6, 10);

        var dateFrom = new Date(fromYear, fromMonth - 1, fromDD);
        var dateTo = new Date(toYear, toMonth - 1, toDD);
        var currentDate = new Date();

        
        if (dateTo < dateFrom) {
            isValidDate = true;           
        }
        else {                
            isValidDate = false;
        }
        return isValidDate;
    }
    /**
     * dropdown values
     */
    
    var sJVPercentageHtml="";
    $scope.getDropdownValues = function(){ //initialise
        $http.get('app/jvType/getJVTypeNameList').success(function(datas) {
            $scope.jvTypeList = datas;
        }).error(function(datas) {
        });
        $http.get('app/jvType/getJVPartnerList').success(function(datas) {
            $scope.jvPartnerList = datas;
            console.log("$scope.jvPartnerList:::::::::::::::::::JVPARTNER:::dROPDOWN");
            console.log($scope.jvPartnerList);
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
              /*  $("#txtJVPartner option:selected").each(function (index, option) { 
                    option.remove();                     
                }); */
                $("#txtJVPartner").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                      $("#shareOfJVCodeDiv").empty();
                      var jvpCodes = "", jvpShortNames="";
                      angular.forEach($scope.jvTypeData.jvPartner, function (item, key) {                         
                          if($scope.jvTypeData.jvPartner.length>0){
                              debugger;
                              if($scope.jvTypeData.jvPartner[key]!=undefined){
                                  var jvPartName = $scope.jvTypeData.jvPartner[key].jvPartnerShortName;
                                  var jvPartCode = $scope.jvTypeData.jvPartner[key].jvPartnerCode;
                                  $scope.createPercentOfShareForJVPartner(jvPartCode,jvPartName,key);     
                                  
                                  if(jvpCodes=="" && jvpShortNames==""){
                                      jvpCodes = $scope.jvTypeData.jvPartner[key].jvPartnerCode;
                                      jvpShortNames = $scope.jvTypeData.jvPartner[key].jvPartnerShortName;
                                  }else{
                                      jvpCodes +=","+ $scope.jvTypeData.jvPartner[key].jvPartnerCode;
                                      jvpShortNames +=","+ $scope.jvTypeData.jvPartner[key].jvPartnerShortName;
                                  }       
                                  $scope.jvTypeData.jvPartnerCode = jvpCodes;
                                  $scope.jvTypeData.jvPartnerShortName = jvpShortNames;
                              }                             
                          }else{
                              $("#shareOfJVCodeDiv").html('');
                          }
                      });
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 2, false);

              
            }).error(function(datas) {
            });

        $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.serviceList = datas;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                    $("#txtJVService").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                           var serviceCodes="";
                          if($scope.jvTypeData.jvService.length>0){
                              angular.forEach($scope.jvTypeData.jvService, function (item, key) {
                                  if(serviceCodes==""){
                                      serviceCodes = item;
                                  }else{
                                      serviceCodes +=","+ item;
                                  }       
                                  $scope.jvTypeData.serviceCode = serviceCodes;
                              });
                          }else{
                          }
                          console.log($scope.jvTypeData.serviceCode);
                        }
                    });
                    
                    $("#txtJVService").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                   
                }, 2, false);
                
               
               
            }).error(function(datas) {
        });
        
      
    } //getDropdownValues - End 
    
    $scope.getDropdownValues(); //declared 
   
    $scope.cancel=function(){
        $state.go('app.finance.transaction.jvaccounts.jvtype.list');
    } 
    
    $scope.jvLabelName= []; $scope.jvLabelCode= []; 
    $scope.createPercentOfShareForJVPartner= function(jvCode,jvName,key){      
        
        $scope.jvLabelName[key] = jvName;
        $scope.jvLabelCode[key]= jvCode;
        sJVPercentageHtml='<div class="form-group width_50 pull-left" ng-model="jvTypeData.jvSharePercent" id="shareOfJVName_'+key+'">'+
                              '<label class="col-md-2 width_40 control-label" ng-model="jvLabelName['+key+']" >'+jvName+'</label>'+
                              '<div class="col-md-4 padding-left-5 padding-right-5">'+
                                  '<input type="text" class="form-control col-md-2" id="percentOfshare" name="percentOfshare" '+
                                    'ng-model="jvAgreementModelPercentData.percentageOfShare'+key+'" '+ 
                                    'ng-blur="pushJVShareToModelData(jvAgreementModelPercentData.percentageOfShare'+key+',jvLabelCode,jvLabelName,'+key+')" />'+                                    
                              '</div>'+
                              '<span class="width_5 pull-left line-height-30">%</span>'+
                          '</div>';       
        
        $("#shareOfJVCodeDiv").append($compile(sJVPercentageHtml)($scope));        
    }
   
    
    $scope.pushJVShareToModelData = function(jvShare,jvCode,jvName, ui){
        var object = new Object();
        object.jvCode = jvCode[ui];
        object.jvName = jvName[ui];
        object.jvShare = jvShare;
        
        angular.forEach($scope.jvTypeData.jvSharePercent, function (row, index) {
            if(row.jvName ==jvName[ui]){
                $scope.jvTypeData.jvSharePercent.splice(index, 1);
            }
        });
        
        $scope.jvTypeData.jvSharePercent.push(object);
    }
    
   
    /**
     * Save Functionality ****************************
     */
    $scope.submit = function(jvTypeDefnForm,jvTypeData) {
        $scope.jvTypeData.validFromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.jvTypeData.validToDate =  $scope.returnEmptyForUndefined($("#txtToDate").val());
        debugger;
        console.log($scope.jvTypeData);
        if($scope.jvTypeData.jvSharePercent.length>0){
            if($scope.jvTypeData.jvService.length>0){
                var isValidDt = $scope.compareDate($scope.jvTypeData.validFromDate,$scope.jvTypeData.validToDate);
                if(!isValidDt){
                    if (new validationService().checkFormValidity($scope.jvTypeDefnForm)) {               
                        $scope.save();
                    } else {
                        toaster.pop('error', "Please fill the required fields", 
                                logger.getErrorHtmlNew($scope.jvTypeDefnForm.$validationSummary), 5000, 'trustedHtml');
                    }
                }else{
                    logger.logError("'Valid To' should be greater than 'Valid From'");
                }
            }else{
                logger.logError("Please select atleast one Service");
            }           
        }else{
            logger.logError("Please select atleast 1 Jv partner and enter atleast 1 'Percentage of Sharing' ");
        }
        
    };
    
    $scope.returnEmptyForUndefined=function(value){
        if(value==undefined)
            value="";
        
        return value;
    }
    
    $scope.save= function(){
        if($scope.edit){
            
            $http.post('app/jvType/updatejvTypeDefn', $scope.jvTypeData).success(function(result) {
                if (result.success == false) {
                    logger.logError("Unable to update");
                } else {
                    $location.path("/transaction/jvaccounts/jvtypedefn/list");
                    logger.logSuccess("Updated successfully");
                }
            });
        }else{
            console.log($scope.jvTypeData);
            $http.post('app/jvType/savejvTypeDefn', $scope.jvTypeData).success(function(result) {
                if (result.success == false) {
                    logger.logError("Unable to save");
                } else {
                    $location.path("/transaction/jvaccounts/jvtypedefn/list");
                    logger.logSuccess("Saved successfully");
                }
            });
        }
        
    }
    
    /**
     * Edit Functionality
     */
   
    
    $scope.cancel= function(){
        $state.go('app.finance.transaction.jvaccounts.jvtypedefn.list');
    }
});
app.controller('jvtypeDefnEditctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, 
        $modal, utilsService,$state,$controller,$timeout,$compile,validationService,toaster, $stateParams) {
    
    $scope.jvTypeData={
            jvTypeCode:'',
            jvTypeName:'',
            validFromDate:'',
            validToDate:'',
            jvPartner:[],
            jvService:[],
            serviceCode:'',
            jvSharePercent:[],
            jvTypeDtl:[]
    }
    $scope.jvAgreementModelPercentData={
            percentageOfShare:''
    }
    
    var sJVPercentageHtml="";
    $scope.getDropdownValues = function(){ //initialise
        $http.get('app/jvType/getJVTypeNameList').success(function(datas) {
            $scope.jvTypeList = datas;
        }).error(function(datas) {
        });
        $http.get('app/jvType/getJVPartnerList').success(function(datas) {
            $scope.jvPartnerList = datas;
            }).error(function(datas) {
            });

        $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.serviceList = datas;
               
            }).error(function(datas) {
        });
        
      
    } //getDropdownValues - End 
    
    $scope.getDropdownValues(); //declared 
      
    $scope.jvLabelName= []; $scope.jvLabelCode= []; 
    $scope.createPercentOfShareForJVPartner= function(jvCode,jvName,key){
        $scope.jvLabelName[key] = jvName;
        $scope.jvLabelCode[key]= jvCode;
        sJVPercentageHtml='<div class="form-group width_50 pull-left" ng-model="jvTypeData.jvSharePercent" id="shareOfJVName_'+key+'">'+
                              '<label class="col-md-2 width_40 control-label" ng-model="jvLabelName['+key+']" >'+jvName+'</label>'+
                              '<div class="col-md-4 padding-left-5 padding-right-5">'+
                                  '<input type="text" class="form-control col-md-2" id="percentOfshare" name="percentOfshare" '+
                                    'ng-model="jvAgreementModelPercentData.percentageOfShare'+key+'" '+ 
                                    'ng-blur="pushJVShareToModelData(jvAgreementModelPercentData.percentageOfShare'+key+',jvLabelCode,jvLabelName,'+key+')" />'+                                    
                              '</div>'+
                              '<span class="width_5 pull-left line-height-30">%</span>'+
                          '</div>';       
        
        $("#shareOfJVCodeDiv").append($compile(sJVPercentageHtml)($scope));        
    }
   
    
    $scope.pushJVShareToModelData = function(jvShare,jvCode,jvName, ui){
        var object = new Object();
        object.jvCode = jvCode[ui];
        object.jvName = jvName[ui];
        object.jvShare = jvShare;
        
        angular.forEach($scope.jvTypeData.jvSharePercent, function (row, index) {
            if(row.jvName ==jvName[ui]){
                $scope.jvTypeData.jvSharePercent.splice(index, 1);
            }
        });
        
        $scope.jvTypeData.jvSharePercent.push(object);
    }
    
    
    $scope.compareDate = function(validFromDate,validToDate) {
        debugger;
        var isValidDate = false;
        var fromDD = validFromDate.substring(0, 2);
        var fromMonth = validFromDate.substring(3, 5);
        var fromYear = validFromDate.substring(6, 10);
        
        var toDD = validToDate.substring(0, 2);
        var toMonth = validToDate.substring(3, 5);
        var toYear = validToDate.substring(6, 10);

        var dateFrom = new Date(fromYear, fromMonth - 1, fromDD);
        var dateTo = new Date(toYear, toMonth - 1, toDD);
        var currentDate = new Date();

        
        if (dateTo < dateFrom) {
            isValidDate = true;           
        }
        else {                
            isValidDate = false;
        }
        return isValidDate;
    }
    
        var jvTypeDefnCodes = $location.search().jvTypeDefnCode;
        if(jvTypeDefnCodes == undefined || jvTypeDefnCodes == null || jvTypeDefnCodes ==""){
            $scope.edit=false;
        }else{
            $scope.edit = true;
         
            var myURL = 'app/jvType/getJvTypeDefnEdit';
            $http({
                url : myURL,
                data : jvTypeDefnCodes,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(result) {
                $scope.edit = true;
                $scope.jvTypeData = result;
                console.log("$scope.jvTypeData:::::::::::EDIT_DATA::::::::::::::::::::::::::;;");
                console.log($scope.jvTypeData);
                
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                    $("#txtJVPartner").multiselect({
                        maxHeight: 400,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                          $("#shareOfJVCodeDiv").empty();
                          angular.forEach($scope.jvTypeData.jvPartner, function (item, key) {
                              if($scope.jvTypeData.jvPartner.length>0){
                                  if($scope.jvTypeData.jvPartner[key]!=undefined){
                                      var jvPartName = $scope.jvTypeData.jvPartner[key].jvPartnerShortName;
                                      var jvPartCode = $scope.jvTypeData.jvPartner[key].jvPartnerCode;
                                      $scope.createPercentOfShareForJVPartner(jvPartCode,jvPartName,key);
                                  }
                              }else{
                                  $("#shareOfJVCodeDiv").html('');
                              }
                          });
                        }
                      });
                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                    
                    $("#txtJVService").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                            var serviceCodes="";
                            if($scope.jvTypeData.jvService.length>0){                                  
                                angular.forEach($scope.jvTypeData.jvService, function (item, key) {
                                    if(serviceCodes==""){
                                        serviceCodes = item;
                                    }else{
                                        serviceCodes +=","+ item;
                                    }       
                                    $scope.jvTypeData.serviceCode = serviceCodes;
                                });
                            }else{
                            }
                            console.log($scope.jvTypeData.serviceCode);
                          }
                      });
                    
                    $("#txtJVService").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                    
                    var valArr = result.jvPartner, i = 0, size = valArr.length;                    
                    for (i; i < size; i++) {
                       $("#txtJVPartner").find("option[label="+valArr[i].id+"]").prop("selected", "selected");
                       $("#txtJVPartner").multiselect("refresh");
                       angular.forEach($scope.jvTypeData.jvSharePercent, function(row,index){
                           if(valArr[i].id == row.jvName){
                               var jvPartName = row.jvName;
                               var jvPartCode = row.jvCode;                      
                               $scope.createPercentOfShareForJVPartner(jvPartCode,jvPartName,index);    
                               $scope.jvAgreementModelPercentData['percentageOfShare'+index] = row.jvShare;
                           }                           
                       });
                    }
                    
                 }, 2, false);  
                
            }).error(function(data) {
            });
        }
    
        $scope.getOptionId=function(option){
            return option.id;
        }
        
        
        /**
         * Update Functionality ****************************
         */
        $scope.submit = function(jvTypeDefnForm,jvTypeData) {
            $scope.jvTypeData.validFromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
            $scope.jvTypeData.validToDate =  $scope.returnEmptyForUndefined($("#txtToDate").val());
            debugger;
            console.log($scope.jvTypeData);
            if($scope.jvTypeData.jvSharePercent.length>0){
                if($scope.jvTypeData.jvService.length>0){
                    var isValidDt = $scope.compareDate($scope.jvTypeData.validFromDate,$scope.jvTypeData.validToDate);
                    if(!isValidDt){
                        if (new validationService().checkFormValidity($scope.jvTypeDefnForm)) {
                            $scope.update();
                        } else {
                            toaster.pop('error', "Please fill the required fields", 
                                    logger.getErrorHtmlNew($scope.jvTypeDefnForm.$validationSummary), 5000, 'trustedHtml');
                        }
                    }else{
                        logger.logError("'Valid To' should be greater than 'Valid From'");
                    }
                }else{
                    logger.logError("Please select atleast one Service");
                }           
            }else{
                logger.logError("Please select atleast 1 Jv partner and enter atleast 1 'Percentage of Sharing' ");
            }
            
        };
        $('#jv_validFromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        }).on("dp.change", function(e) {
            $scope.jvTypeData.validFromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());      
            
        })
        $('#jv_validToDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        }).on("dp.change", function(e) {       
            $scope.jvTypeData.validToDate =  $scope.returnEmptyForUndefined($("#txtToDate").val());        
        })
            
        $scope.returnEmptyForUndefined=function(value){
            if(value==undefined)
                value="";
            
            return value;
        }
        
        $scope.update= function(){
            if($scope.edit){
                console.log($scope.jvTypeData);
                $http.post('app/jvType/updatejvTypeDefn', $scope.jvTypeData).success(function(result) {
                    if (result.success == false) {
                        logger.logError("Unable to update");
                    } else {
                        $state.go('app.finance.transaction.jvaccounts.jvtypedefn.list');
                        logger.logSuccess("Updated successfully");
                    }
                });
            }
            
        }
    
    $scope.cancel= function(){
        $state.go('app.finance.transaction.jvaccounts.jvtypedefn.list');
    }
});    

