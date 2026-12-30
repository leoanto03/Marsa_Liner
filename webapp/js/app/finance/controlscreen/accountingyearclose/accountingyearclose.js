
app.controller('accountingyearcloselistCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, toaster,$window, $state, sharedProperties,validationService) {
    $scope.rowCollection=[];
    $scope.hideEditIcon=true;
    $scope.getListUtil = function() {

    $http.get('accountingYearClose/list').success(function(datas) {
        
        $scope.rowCollection = datas.list;
        
        //forloop...time to ms
        for(var i =0;i<datas.list.length;i++){
            var dateSplitted = datas.list[i].fromdate.split("/").reverse().join("/");
            var  ms = Date.parse(dateSplitted);
            console.log(dateSplitted +" : " +ms)
           datas.list[i].fromdate1=ms;
             }
        //forloop...time to ms
        for(var i =0;i<datas.list.length;i++){
            var dateSplitted = datas.list[i].todate.split("/").reverse().join("/");
            var  ms = Date.parse(dateSplitted);
            console.log(dateSplitted +" : " +ms)
           datas.list[i].todate1=ms;
             }
         
       
        
       
        
        
        }).error(function(datas) {
    });
    };
   
    $scope.accountingYearClose ={
            fromdate :'',
            todate :'',
            location :'',
    }
    $scope.add=function(){
        $location.path("controlscreen/accountingyearclose/add");
    }
    $scope.update = function(rowCollection,index){
        $scope.accountingYearClose.fromdate = $('#previousClosedYear').val();
        $scope.accountingYearClose.todate = $('#yearToBeClosed').val();
        console.log("Collection ::"+rowCollection);
        
        $http.post('accountingYearClose/update',rowCollection).success(function(result) {
            debugger;
            if (result.success == true) {
                ngDialog.close();
                logger.logSuccess("Updated Successfully");
                $scope.getListUtil();
              
            }else
                logger.logError("Please unlock the period FROM \n"+result.list[0].fromdate +"\nTO\n"+result.list[0].todate +"\nfor this Company\n"+"'"+result.list[0].companyCode+"-"+result.list[0].shortname+"'"+"\n first, then try to unlock prior periods.\n");
        });
    }
    $scope.getListUtil();
    $scope.getList = function(){
        $location.url('/controlscreen/accountingyearclose/list');
    }
});

app.controller('accountingyearcloseCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, toaster,$window,$state, sharedProperties,validationService, $timeout) {


/*    timePicker.Culture = new System.Globalization.CultureInfo("en-US");
    timePicker.Culture.DateTimeFormat = new System.Globalization.DateTimeFormatInfo
    {
        ShortDatePattern = "yyyy"
    };*/
    
//    $scope.pl={
//            fromDate:'',
//            toDate:'',
//            company:'',
//            
//         }
    
    $scope.accountingYearClose ={
            fromdate :'',
            todate :'',
            location :'',
            groupid:'',
            groupname:''
            
    }
    var temp = angular.copy($scope.accountingYearClose);
    
    $scope.reset = function(){
        $scope.accountingYearClose = angular.copy(temp);
    };
    
    $scope.cancel = function(){
        $location.path("controlscreen/accountingyearclose/list");
    };
    
    
    //date picker
    $('#previousClosedYear').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
      //date picker
    $('#yearToBeClosed').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
    $scope.onLoadDropdowns = function() {

        $http.get('app/purchaseinvoice/getCompanyList').success(function(datas) {
            
            $scope.companyList = datas;
            }).error(function(datas) {
        });
        $scope.companyGroupList = [];

        var url = 'app/companygroup/companyGroubTableList';
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
                $scope.companyGroupList = $scope.companyGroupList.concat(data.lCompanyGroupBean);
            }
        });
        
        $("#txtCompanyCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        
        console.log($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;    
            $timeout(function() {
                $('#txtCompanyCode').multiselect('deselectAll', false);
                $('#txtCompanyCode').multiselect('updateButtonText');
                $("#txtCompanyCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
      
    };

    $scope.onLoadDropdowns();
    
    $scope.accountingYearClose.groupid = $scope.companyGroupList.groupid;
    $scope.accountingYearClose.groupname = $scope.companyGroupList.groupname;
   if($scope.accountingYearClose.groupid != '' && $scope.accountingYearClose.groupid != undefined){
       
       $("#txtCompanyCode").multiselect({
           maxHeight: 200,   
           includeSelectAllOption: true,
           disableIfEmpty: true,
           enableCaseInsensitiveFiltering: true,
           onDropdownHide: function (event) {
               
           }
         });
       
       console.log($('#form_code_id').val());
       $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
           debugger;           
           $scope.companyList = datas;    
           $timeout(function() {
               $('#txtCompanyCode').multiselect('deselectAll', false);
               $('#txtCompanyCode').multiselect('updateButtonText');
               $("#txtCompanyCode").multiselect('rebuild');
           
           }, 2, false);
           $("#multiselect-button").addClass("width_100 input-sm line-height-5");
           }).error(function(datas) {
       }); 
   }
    
    $scope.$watch('accountingYearClose.groupid', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
           console.log(newValue);
         var url = 'app/companygroup/editDetList?groupId='+newValue;
         $http.get(url).success(function(data) {
             

             $scope.companyList = data.lCompanyGroupBean;
             
             $("#txtCompanyCode").multiselect({
                 maxHeight: 200,   
                 includeSelectAllOption: true,
                 disableIfEmpty: true,
                 enableCaseInsensitiveFiltering: true,
                 onDropdownHide: function (event) {
                     
                 }
               });
        //     var companyList = [];
             $timeout(function() {
                 $('#txtCompanyCode').multiselect('deselectAll', false);
                 $('#txtCompanyCode').multiselect('updateButtonText');
                 $("#txtCompanyCode").multiselect('rebuild');
             
             }, 2, false);
             $("#multiselect-button").addClass("width_100 input-sm line-height-5");
           
            
        }).error(function(data) {
            
       });
           
        } 
        
        else{
            
            
            $("#txtCompanyCode").multiselect({
                maxHeight: 200,   
                includeSelectAllOption: true,
                disableIfEmpty: true,
                enableCaseInsensitiveFiltering: true,
                onDropdownHide: function (event) {
                    
                }
              });
            
            console.log($('#form_code_id').val());
            $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                debugger;           
                $scope.companyList = datas;    
                $timeout(function() {
                    $('#txtCompanyCode').multiselect('deselectAll', false);
                    $('#txtCompanyCode').multiselect('updateButtonText');
                    $("#txtCompanyCode").multiselect('rebuild');
                
                }, 2, false);
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }).error(function(datas) {
            }); 
        }
    });
    
    
    $scope.saveCheck = false;
    $scope.save=function(accountingyearcloseForm){
    	$scope.saveCheck = true;
        if (new validationService().checkFormValidity($scope.accountingyearcloseForm)) {
            debugger;
        $scope.accountingYearClose.fromdate = $('#previousClosedYear').val();
        $scope.accountingYearClose.todate = $('#yearToBeClosed').val();
        if($scope.companyCodes.length>0){
            $scope.accountingYearClose.location=$scope.companyCodes.join(",");
        }
        $http.post('accountingYearClose/save',$scope.accountingYearClose).success(function(result){
            debugger;
            if (result.success == false) {
            	$scope.saveCheck = false;
                logger.logError(result.errors);
            }
            else if (result.success==true) {
                logger.logSuccess("Accounting Period Closed Successfully!");
                $location.path("controlscreen/accountingyearclose/list");
            }
           
        }).error(function(result){
        	$scope.saveCheck = false;
            logger.logError('please try again ');
        });
        }else {
        	$scope.saveCheck = false;
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.accountingyearcloseForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
});