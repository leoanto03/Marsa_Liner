app.controller('dfreportCtrl', function(
        $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout, $window,$localStorage) {   
    
    $scope.resetData=function(){
        $scope.quotation = {              
                voyage : '',
                filename : '',
                customerid :''   
            };
            $scope.cleardata('customerid');
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.quotation = {           
            voyage : '',
            filename : '',
            customerid :'', 
            slotid:''    
        };
    $http.post('app/pricingreport/getVoyage').success(function(data){
        $scope.voyageList=data.lPricingReportBean;
    }).error(function(datas){
        logger.logError("Error");
    });
    
    
    $http.post('app/commonUtility/getCustomerList').success(function(data){
        $scope.customerList=data;
    }).error(function(datas){
        logger.logError("Error");
    });
    
    
    $scope.getDropDownList = function() {
        $http.post('app/commonUtility/getCustomerList').success(function(data){
            $scope.customerList=data;
            
            $timeout(function() { 
                $("#customerid").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                        var ct=""; 
                      if($scope.customerList.length>0){   
                          $scope.quotation.customer ='';
                         angular.forEach($scope.quotation.customerid, function (item, key) {
                             if(ct==""){
                                 ct = "'"+item.id+"'";
                             }else{
                                 ct +=",'"+ item.id+"'";
                             }       
                             $scope.quotation.customer = ct;
                         });
                      }else{
                          $scope.quotation.customer = '';
                      }
                    }
                  });
                $("#customerid").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
            
            $timeout(function() { 
                $("#customerid").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                        var ct=""; 
                      if($scope.customerList.length>0){   
                          $scope.quotation.customer ='';
                         angular.forEach($scope.quotation.customerid, function (item, key) {
                             if(ct==""){
                                 ct = "'"+item.text+"'";
                             }else{
                                 ct +=",'"+ item.text+"'";
                             }       
                             $scope.quotation.customer = ct;
                         });
                      }else{
                          $scope.quotation.customer = '';
                      }
                    }
                  });
                $("#customerid").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
        }).error(function(data) {
        });

    }
    $scope.getDropDownList();
    
    $http.get('app/loadingSummary/dropDownList').success(function(data){
        $scope.slotList = data.slotList;
    }).error(function(datas){
        logger.logError("Error");
    });
   

    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    
    

    $scope.currentrateonfile=function(){
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.quotation.validFrom = $('#validFrom').val();
        $scope.quotation.validTo = $('#validTo').val();
        
        $scope.filename="CurrentRateonfile"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.quotation.filename="CurrentRateonfile"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/pricingreport/currentRateonfile', $scope.quotation).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    $scope.reset =function(){
        $scope.quotation.voyage = "";
        $scope.quotation.customerid = "";
        $scope.quotation.slotid = "";
        
    }
    
    
    $scope.excelExport=function(){
        var newcustname;
        var newslotname;
      var   custslot = false;
      var   slot = false;
        $scope.quotation.customerid=$scope.quotation.customer; 
        
   
        if( ($scope.quotation.customerid.indexOf(",")>=0 && ($scope.quotation.slotid!=null && $scope.quotation.slotid!='')) ||($scope.quotation.customerid.indexOf(",")<0) ){
            custslot = true;
      
        }
        
        else  if( (($scope.quotation.voyage!=null && $scope.quotation.voyage !='')&&($scope.quotation.slotid!=null && $scope.quotation.slotid!=''))  ){

            slot = true;
            
            
        }
        
        else{   
            logger.logError("Slot is necessary for multiple customer selection!");

        }

      if(custslot == true){

        $http.post('app/pricingreport/dfcount', $scope.quotation).success(function(result) {
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
            $scope.filename="DF_"+$scope.quotation.voyage+"_"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.quotation.filename="DF_"+$scope.quotation.voyage+"_"+day+""+mon+""+yr+""+n+""+s+""+ms;
            if($scope.quotation.voyage !=""  || $scope.quotation.voyage !=""  && $scope.quotation.slotid !="" ){
                
                if (result > 1) {
                
            $http.post('app/pricingreport/voyageDetails', $scope.quotation).success(function(data) {
                

                $('#exportXl').remove();
                $('.excel').append('<div id="exportXl"></div>');
                        var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');

                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }else {
                if(($scope.quotation.customerid != "" && $scope.quotation.customerid != null)&&($scope.quotation.slotid != "" && $scope.quotation.slotid != null)){
                    for(var i=0;i <$scope.slotList.length;i++){
                        if($scope.slotList[i].id ==$scope.quotation.slotid)
                        {
                            newslotname = $scope.slotList[i].text;
                        }
                    } 
                  
                    $scope.newcustnameError=''; 
                    var a = '';
                    for(var i=0;i <$scope.customerList.length;i++){                      
                        var str = $scope.quotation.customerid;
                        $scope.newcustname = str.split(',');
                            for (var j = 0; j < $scope.newcustname.length; j++) {

                                if ($scope.newcustname[j] == "'" + $scope.customerList[i].id + "'") {
                                    if(a == ''){
                                        a =  $scope.customerList[i].text;
                                    }else{
                                      a = a +   $scope.customerList[i].text +",";
                                    }

                                }

                            }      
                            
                    }
                    $scope.newcustnameError = a;
                    logger.logError("Loading not available for the Voyage - " + $scope.quotation.voyage  + " and Slot - " + newslotname + " and Customer - " +  $scope.newcustnameError  ); 

            }
                else if($scope.quotation.customerid != "" && $scope.quotation.customerid != null){
                    $scope.newcustnameError=''; 
                    var a = '';
                    for(var i=0;i <$scope.customerList.length;i++){
                        var str = $scope.quotation.customerid;
                        $scope.newcustname = str.split(',');
                        
                        for (var j = 0; j < $scope.newcustname.length; j++) {

                            if ($scope.newcustname[j] == "'" + $scope.customerList[i].id + "'") {
                                if(a == ''){
                                    a =  $scope.customerList[i].text;
                                }else{
                                  a = a +   $scope.customerList[i].text +",";
                                }

                            }

                        }      
                        
                }
                $scope.newcustnameError = a;                  
                    
                    
                    
                    logger.logError("DF / SWAP Loading not available for the Voyage - " + $scope.quotation.voyage  + " and Customer - " + $scope.newcustnameError ); 
                
                
                
                
                
                }
            }
            }
            else{
                logger.logError("Please select Voyage");
            }
             
            });
        
        
       
      
      
        }
       if(slot == true){
            $http.post('app/pricingreport/dfcount', $scope.quotation).success(function(result) {
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                
                $scope.filename="DF_"+$scope.quotation.voyage+"_"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
                $scope.quotation.filename="DF_"+$scope.quotation.voyage+"_"+day+""+mon+""+yr+""+n+""+s+""+ms;
                if($scope.quotation.voyage !=""  || $scope.quotation.voyage !=""  && $scope.quotation.slotid !="" ){
                    
                    if (result > 1) { 
                    
                $http.post('app/pricingreport/voyageDetails', $scope.quotation).success(function(data) {
                    

                    $('#exportXl').remove();
                    $('.excel').append('<div id="exportXl"></div>');
                            var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                        
                           $('#exportXl').append(file);
                           $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');

                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                }else {
                    if($scope.quotation.slotid != "" && $scope.quotation.slotid != null){
                        for(var i=0;i <$scope.slotList.length;i++){
                            if($scope.slotList[i].id ==$scope.quotation.slotid)
                            {
                                newslotname = $scope.slotList[i].text;
                            }
                        } 
                      
                       
                        logger.logError("Loading not available for the Voyage - " + $scope.quotation.voyage  + " and Slot - " + newslotname ); 

                }
                
                }
                }
                else{
                    logger.logError("Please select Voyage");
                }
                 
                });
        }
    }
    
});
