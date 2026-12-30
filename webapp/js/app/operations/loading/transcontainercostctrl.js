app.controller('transContainerCostCtrl', function($scope, $rootScope,sharedProperties,validationService,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    
    $scope.translo={vessel:'',
            voyage:'',
            port:'',
            containerNo:'',
            customer:'',
            account:'Customer'
    }
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.portList=[];
    $scope.mloList=[];
    
    $scope.accountList=[];
    
    $scope.getAccountType = function() {
        var data = {};
        data["id"] = "Customer";
        data["text"] = "Customer";
        $scope.accountList.push(data);
        data = {};
        data["id"] = "MARSALINER";
        data["text"] = "MARSALINER";
        $scope.accountList.push(data);
      

    }

    $scope.dropdown=function(){
        $scope.getAccountType();
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
                           
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
            console.log($scope.vesselList);
        });
  
        
    }
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontcost/voyageport',newValue).success(function(data) {
                $scope.portList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
        }
     });
  
    
    $scope.checknllvalue=function(value){
        if(value == undefined || value == null || value == 'null' || value =='' ){
            value=''
        } else{
            value=''+value;
            }
                
                return value;
    }
    function getgridData(res, hash) {
        
     
        
        $('#containerCost').handsontable('loadData', res);
        
    }
    
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList=data; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
            $scope.voyageList=[];
            $scope.translo.voyage='';
        }
     });
    
    $scope.rowCollection=[];
    $scope.submit=function(){
        $scope.rowCollection.push($scope.translo);
        console.log($scope.translo);
        $http.post('app/transcontcost/submit',$scope.translo).success(function(data) {
            $scope.rowCollection=data.lTransContainerDetailsBean; 
            console.log("data.lTransContainerDetailsBean");
            console.log(data.lTransContainerDetailsBean);
            $scope.handsontable($scope.rowCollection);
            
            $('#searchgrid').on('keyup', function (event) {
                var value = ('' + this.value).toUpperCase(), row, col, r_len, c_len, td;
                var example = $('#containerCost');
                var data = $scope.rowCollection;
                var searcharray = [];
                if (value) {
                  
                    for (row = 0, r_len = data.length; row < r_len; row++) {
                        
                        if ($scope.checknllvalue(data[row].account).toUpperCase().indexOf(value) !== -1 ||      $scope.checknllvalue(data[row].actualVoyage).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].approveby).toUpperCase().indexOf(value) !== -1  || 
                            $scope.checknllvalue(data[row].containerNo).toUpperCase().indexOf(value) !== -1 ||  $scope.checknllvalue(data[row].currency).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].customer).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].customerCode).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].deletion).toUpperCase().indexOf(value) !== -1   || 
                            $scope.checknllvalue(data[row].dischargeDT).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].exrate).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].fpod).toUpperCase().indexOf(value) !== -1   ||  $scope.checknllvalue(data[row].fromdate).toUpperCase().indexOf(value) !== -1  || $scope.checknllvalue(data[row].id).toUpperCase().indexOf(value) !== -1  || 
                            $scope.checknllvalue(data[row].invoice).toUpperCase().indexOf(value) !== -1  ||      $scope.checknllvalue(data[row].itt).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].others).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].pod).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].pol).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].polseq).toUpperCase().indexOf(value) !== -1  || 
                            $scope.checknllvalue(data[row].port).toUpperCase().indexOf(value) !== -1  ||        $scope.checknllvalue(data[row].remarks).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].renomination).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].rotation).toUpperCase().indexOf(value) !== -1  || 
                            $scope.checknllvalue(data[row].slotCode).toUpperCase().indexOf(value) !== -1  ||     $scope.checknllvalue(data[row].slotNam).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].stack).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].storage).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].noofday).toUpperCase().indexOf(value) !== -1  || 
                            $scope.checknllvalue(data[row].todate).toUpperCase().indexOf(value) !== -1  ||      $scope.checknllvalue(data[row].totalbc).toUpperCase().indexOf(value) !== -1   ||  $scope.checknllvalue(data[row].totaltc).toUpperCase().indexOf(value) !== -1  ||  $scope.checknllvalue(data[row].vessel).toUpperCase().indexOf(value) !== -1  ||  
                            $scope.checknllvalue(data[row].voyage).toUpperCase().indexOf(value) !== -1) {
                            searcharray.push(data[row]);
                            //break;
                              
                            }
                            else {
                            
                            }
                          
                         
                    }
                   
                    getgridData(searcharray, "1");
                }
                else {
                    getgridData(data, "1");
                }
            });
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
    }
   // $scope.submit();
    
    $scope.insertData=function(){
        console.log($scope.translo);

        var gtdata = JSON.stringify($("#containerCost").handsontable("getData"));
        var gtJSON = JSON.parse(gtdata);
        var obj={
                lTransContainerDetailsBean : gtJSON
        }
        $http.post('app/transcontcost/insertData',obj).success(function(data) {
            if(data.success == true){
                logger.logSuccess("Data Saved Successfully");
            }else{
                logger.logError("Error Please Try Again");
            }
          
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
    }
    
    $scope.excel=function(rowCollection){  
        
      var objWholeData = {

               'lTransContainerDetailsBean'  : $scope.rowCollection,

          };  
       $http.post("app/transcontcost/generateExcel",objWholeData).success(function(response) {
            

              
                 $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/TransContainerCostDetails.xlsx" download="TransContainerDetails.xlsx"></a>');
                 $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');

          }).error(function(result) {
              logger.logError("Error Please Try Again");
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

        
    }
    
    $scope.bulkapprove=function(){
        
        var gtdata = JSON.stringify($("#containerCost").handsontable("getData"));
        var gtJSON = JSON.parse(gtdata);
        var isValid=true;
        var warningMsg = "";
        var selectedList = $filter('filter')(gtJSON, {
            
            checked : true
        });
        if (selectedList == '' || selectedList == undefined || selectedList.length == 0 ) {
            warningMsg += "<li>Please Select Any One Container's to approve</li>";
            isValid = false;

        }
        if (isValid) {
            var obj={
                    lTransContainerDetailsBean : selectedList
            }
            $http.post('app/transcontcost/approveData',obj).success(function(data) {
                if(data.success == true){
                    logger.logSuccess("Data Approved Successfully");
                }else{
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }
    
      
    $scope.handsontable=function(data){


        var hot = $("#containerCost").handsontable({
            data : data,
            fillHandle : false,
            minSpareRows : 0,
            fixedColumnsLeft : 6,
            manualColumnFreeze : true,
            colHeaders : ["", "ROTATION", "VOYAGE", "CUSTOMER","POT",  "CONTAINER NO","ACCOUNT","CURRENCY","EX Rate",
                           "STORAGE", "DELETION","RE-NOMINATION","ITT","OTHERS","TOTAL_TC","TOTAL_BC","INVOICE NO","REMARKS" ],
            colWidths : [ 50,200, 100,90, 90, 100, 100, 100, 100, 100 ,100, 100, 100, 100, 100,100,100,300],
            columns : [{
                
                data: 'checked',
                type: 'checkbox'
                
            }, {

                "data" : "rotation"
                    
            },{

                "data" : "voyage"
                    
            },{
                "data" : "customer",
              
            }, {
                "data" : "pod",
              
            }, {
                "data" : "containerNo"
              
            }, {
                "data" : "account",
                "type" : 'autocomplete',
                "source" : ["Customer", "MARSALINER"]
              
            }, {
                "data" : "currency",
                "type" : 'autocomplete',
                "source" : [ "USD", "AED","LKR"]
              
            }, {
                "data" : "exrate",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "storage",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "deletion",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "renomination",
                "format" : "0.00",
                "type" : "numeric"
            },  {
                "data" : "itt",
                "format" : "0.00",
                "type" : "numeric"
            },{
                "data" : "others",
                "format" : "0.00",
                "type" : "numeric"
            },{
                "data" : "totaltc",
                "format" : "0.00",
                "type" : "numeric"
            },{
                "data" : "totalbc",
                "format" : "0.00",
                "type" : "numeric"
            },{
                "data" : "invoice"
            } ,{
                "data" : "remarks"
            } ],
            autoWrapRow : true,
            contextMenu : false,
           
            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {
                    var row=changes[i][0];
                    
                    if(changes[i][1] == 'currency'){
                        if(changes[i][3] == 'AED'){
                            $("#containerCost").handsontable('setDataAtRowProp', row, 'exrate', 3.67, 'convert');
                        }
                        if(changes[i][3] == 'USD'){
                            $("#containerCost").handsontable('setDataAtRowProp', row, 'exrate', 1, 'convert');
                        }
                        if(changes[i][3] == 'LKR'){
                            $("#containerCost").handsontable('setDataAtRowProp', row, 'exrate', 144.27, 'convert');
                        }
                        
                        
                       
                    }
                    
                    if(changes[i][1] == 'storage' || changes[i][1]=='deletion' || changes[i][1]=='renomination' || changes[i][1]=='itt' || 
                            changes[i][1]=='others' || changes[i][1]=='exrate' ){
                       var storage=  $("#containerCost").handsontable('getDataAtRowProp',row, 'storage');
                       var deletion= $("#containerCost").handsontable('getDataAtRowProp',row, 'deletion');
                       var renomination= $("#containerCost").handsontable('getDataAtRowProp',row, 'renomination');
                       var itt=$("#containerCost").handsontable('getDataAtRowProp',row, 'itt');
                       var others= $("#containerCost").handsontable('getDataAtRowProp',row, 'others');
                       var exrate= $("#containerCost").handsontable('getDataAtRowProp',row, 'exrate');
                       
                       if(changes[i][1] == 'storage')
                           storage = changes[i][3];
                       
                                       
                       if(changes[i][1] == 'deletion')
                           deletion = changes[i][3];
                       
                       if(changes[i][1] == 'renomination')
                           renomination = changes[i][3];
                       
                       if(changes[i][1] == 'itt')
                           itt = changes[i][3];
                       
                       if(changes[i][1] == 'others')
                           others = changes[i][3];
                       
                       if(changes[i][1] == 'exrate')
                           exrate = changes[i][3];
                       
                       
                      var total=(isNaN(parseInt(storage)) ? 0 : parseFloat(storage))+
                                 (isNaN(parseInt(deletion)) ? 0 : parseFloat(deletion))+
                                 (isNaN(parseInt(renomination)) ? 0 : parseFloat(renomination))+
                                 (isNaN(parseInt(itt)) ? 0 : parseFloat(itt))+ (isNaN(parseInt(others)) ? 0 : parseFloat(others));
                      
                      
                      
                      $("#containerCost").handsontable('setDataAtRowProp', row, 'totaltc', total, 'convert');
                      if(exrate!=0.0){
                          $("#containerCost").handsontable('setDataAtRowProp', row, 'totalbc', (total/exrate).toFixed(2), 'convert');      
                      }
                    
                      
                                 
                       
                    }
                  
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};
                
                angular.forEach(data, function(bean, idx) {
                    
                    if(bean.approveby=='Y'){
                    if(r == idx)
                    cellProperties.readOnly = true;
                    }
                  
                });
                
                if ( c === 1 || c === 2 ||  c === 3 ||  c === 4  ||  c === 5 ||  c === 6){                  
                    cellProperties.readOnly = true; }
                return cellProperties;
            }

        });

    
    }
    $scope.dropdown();
});