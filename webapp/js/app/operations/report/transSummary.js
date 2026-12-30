app.controller('transSummaryCtrl', function($scope,$timeout, $rootScope,sharedProperties,validationService,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    
    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;   
    $scope.showEmptyLabel = false;
    $scope.shipmentTermsList=[];
    $scope.shipTermsList=[];
    $scope.getShipmentTerms = function() {
        var data = {};
        data["id"] = "TBL";
        data["text"] = "TBL";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("TBL")
        data = {};
        data["id"] = "CYFO";
        data["text"] = "CYFO";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("CYFO")
       /* data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("FIFO")*/
        data = {};
        data["id"] = "FICY";
        data["text"] = "FICY";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("FICY")
        data = {};
        data["id"] = "STACKUSAGE";
        data["text"] = "STACKUSAGE";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("STACKUSAGE")
        data = {};
        data["id"] = "CYTK";
        data["text"] = "CYTK";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("CYTK")
        data = {};
        data["id"] = "CYCY";
        data["text"] = "CYCY";
        $scope.shipmentTermsList.push(data);
        $scope.shipTermsList.push("CYCY")
      

    }
    /*$http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.customerList = datas.lQuotationBean;
        $timeout(function() {
            $('#customer_id').multiselect('deselectAll', false);
            $('#customer_id').multiselect('updateButtonText');
            $("#customer_id").multiselect('rebuild');
       
        }, 2, false);
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });*/

    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.customerList = datas;
        $timeout(function() {
            $('#customer_id').multiselect('deselectAll', false);
            $('#customer_id').multiselect('updateButtonText');
            $("#customer_id").multiselect('rebuild');
       
        }, 2, false);
    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.typeOfFile=[];
    $scope.getTypeofFile = function() {
        var data = {};
        data["id"] = "Terminal";
        data["text"] = "Terminal Wise";
        $scope.typeOfFile.push(data);        
        data = {};
        data["id"] = "UNCode";
        data["text"] = "UN Code Wise";
        $scope.typeOfFile.push(data);
      
    }
   
    $("#customer_id").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#shipmentterms_id").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#pol_id").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#pod_id").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    
    
    
    $scope.exportdischargeData = function() {

        $('.LoadingIndicator').show();
               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               if($scope.shipmentterms!=undefined){
               $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
               }
               
               if($scope.pol!=undefined){
                   $scope.translo.pol =$scope.pol.toString().split(",").join("','");
                }
               if($scope.pod!=undefined){
                   $scope.translo.pod =$scope.pod.toString().split(",").join("','");
                }
               
               if($scope.customer!=undefined){
                   $scope.translo.customer =$scope.customer.toString().split(",").join("','");
                }
               $scope.translo.mrnno="";
               
               
               $scope.filename="TSDL_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.translo.filename="TSDL_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
               $scope.translo.mean=true;
               $http.post('app/transDisLoad/exportExcel',$scope.translo).success(function(result) {
                   $('.LoadingIndicator').hide();
                   $('#exportXl').remove();
                   $('.test').append('<div id="exportXl"></div>');
                 var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                       
                          $('#exportXl').append(file);
                          $("#tbExcelExport").bind('click', function() {
                          });
                          $('#tbExcelExport').simulateClick('click');
                   
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
     
           
       
       }
    $scope.exportTxt = function() {

        $('.LoadingIndicator').show();
 
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            if($scope.shipmentterms!=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="ManiFest"+day+""+mon+""+yr+""+n+""+s+""+ms+".txt";
            
            $scope.translo.filename="ManiFest"+day+""+mon+""+yr+""+n+""+s+""+ms;
            $scope.translo.mrnno="";
        
            $http.post('app/transSummary/manifestfile',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
 
        
    
    }
  
    $scope.update= function(load_ROTATION_NO){
        $scope.obj = {
                rotation_no : $scope.translo.rotation,
                load_ROTATION_NO : load_ROTATION_NO
            }
        if(load_ROTATION_NO!='' && load_ROTATION_NO!=undefined){
        $http.post('app/transSummary/update1', $scope.obj).success(function(result) {
            if(result){
                logger.logSuccess("Updates Successfully");
                ngDialog.close();
              }

        });
        }else{
            logger.logError("Current Rotation is empty, Please update.");
        }
        
    }
    $scope.closeDialog = function() {
        ngDialog.close();
    };

    
    $scope.exportCSV = function() {
        $('.LoadingIndicator').show();
        $scope.translo.mrnno="";
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="DischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
            
            $scope.translo.filename="DischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
            $http.post('app/transSummary/exportCSVcheck', $scope.translo).success(function(result1) {
                if(result1.transSummaryBean.length>0){
                    logger.logError("Connection vessel rotation is not available, restricted to download the Discharge CSV file.");
                    
                     $scope.objTranslationItemList = result1.transSummaryBean;

                    ngDialog.open({
                        template : 'exportCSV',
                        scope : $scope
                    });
                    
                
                 
                }else{
                    
            $http.post('app/transSummary/exportCSV',$scope.translo).success(function(result) {
                var s = result.fileName.substring(0,1);
                var conType = result.fileName.substring(1);

                if(s=="@"){
                    logger.logError(conType+ " with designation is T/S, but Seal No is empty. Please update.");

            }else{
              
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
            }
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
              
          });
        
    }
   
$scope.exportTblExcelfile = function() {
    $scope.translo.mrnno="";
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
            $scope.filename="DISC_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.translo.filename="DISC_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms;
            if($scope.shipmentterms !=undefined){
                $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                }
            
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
        
            $http.post('app/transSummary/tblfile',$scope.translo).success(function(result) {
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
   
        
    }



$scope.exportloadExcelfile = function() {
    $scope.translo.mrnno="";
    $('.LoadingIndicator').show();
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
            $scope.filename="LOAD_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.translo.filename="LOAD_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms;
            if($scope.shipmentterms !=undefined){
                $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $http.post('app/transSummary/loadtblfile',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
   
        
    }
 $scope.exportLoadlistCSV = function() {
     $scope.translo.mrnno="";
     $('.LoadingIndicator').show();
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
            $scope.filename="LoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
            
            $scope.translo.filename="LoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
            if($scope.shipmentterms !=undefined){
                $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $http.post('app/transSummary/exportLoadlistCSV',$scope.translo).success(function(result) {
                $('#exportXl').remove();
                $('.LoadingIndicator').hide();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
   
        
    }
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
    $scope.porthdrList =[];
    $scope.messageHeaderList=[];
    $scope.dropdown=function(){
        $scope.getShipmentTerms();
        $scope.getTypeofFile();
        $timeout(function() {
            $('#shipmentterms_id').multiselect('deselectAll', false);
            $('#shipmentterms_id').multiselect('updateButtonText');
            $("#shipmentterms_id").multiselect('rebuild');
        
        }, 2, false);
        
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.porthdrList =[];
            
            angular.forEach(datas.lQuotationBean, function(bean, idx) {
                $scope.porthdrList.push(bean.id);
            });
            
            $timeout(function() {
                $('#pol_id').multiselect('deselectAll', false);
                $('#pol_id').multiselect('updateButtonText');
                $("#pol_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#pod_id').multiselect('deselectAll', false);
                $('#pod_id').multiselect('updateButtonText');
                $("#pod_id").multiselect('rebuild');
           
            }, 2, false);
            
        }).error(function(data) {

        });
        
        $http.post('app/transSummary/reportDesign').success(function(data) {
            $scope.messageHeaderList=data.headerList; 
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
        $http.get('app/transRevRpt/lineCode').success(function(data) {
            $scope.lineCodeList=data.commonUtilityBean; 
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
      
        });
        $('#fromdateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
         $("#fromdateDate").on("dp.change", function(e) {
             $scope.translo.fromdate= $("#fromdate").val();
         });

        $('#todateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
        $("#todateDate").on("dp.change", function(e) {
            $scope.translo.todate= $("#todate").val();
        });
        
    }
    $scope.dropdown();
    $scope.translo={vessel:'',
            voyage:'',
            tvessel:'',
            tvoyage:'',
            port:'',
            fromdate:'',
            todate:'',
            containerNo:'',
            shipmentterms:'',
            pol:'',
            pod:'',
            crvessel:'',
            crvoyage:'',
            typeoffile:'',
            datafrom:'',
            lvessel:'',
            lvoyage:'',
            noofinstalment:'',
            loadrotation:'',
            mrnno:'',
tsPayer:'',
        remarks:'',
        payer:'',
        cargoWgt:'',
        subSlot:'',
        sizeType:'',
        tareWegt:'',
        markNo:'',
        comdes:'',
        notifyAdd:'',
        notifyName:'',
        congAdd:'',
        congName:'',
        shipAdd:'',
        shipName:'',
        billLaddNo:'',
        overLfenBck:'',
        overLfenFrt:'',
        overWidlft:'',
        overHeight:'',
        overWidRht:'',
        outGuage:'',
        setTemp:'',
        unitTemp:'',
        imcoClass:'',
        unno1:'',
        totalWeg:'',
        consignee1:'',
        mrnNo:'',
        pot1:'',
        pot2:'',
        pot3:'',
        originPort:'',
        contact:'',
        agentName:'',
        ackNo:'',
        desISO:'',
        destination:'',
        agentMail:'',
        voyageNU:'',
        sowage:'',
        portcodeDis:'',
        loadvesRotation:'',
        stckUsg:'',
        msgType:'',
        isoCode:'',
        checkDigit:'',
        sealNo:'',
        lineCode:'',
        mloLine:'',
        mean:false    }
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.portList=[];
    $scope.lineCodeList=[];
    
    $scope.reset=function(){
        $scope.translo={vessel:'',
                voyage:'',
                tvessel:'',
                tvoyage:'',
                port:'',
                fromdate:'',
                todate:'',
                containerNo:'',
                shipmentterms:'',
                pol:'',
                pod:'',
                crvessel:'',
                crvoyage:'',
                typeoffile:'',
                datafrom:'',
                lvessel:'',
                lvoyage:'',
                noofinstalment:'',
                loadrotation:'',
                mrnno:''
                    
        }
        $scope.rowCollection=[];
    }
    
/*    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            
            $http.post('app/transcontdetail/voyageport',newValue).success(function(data) {
                $scope.portList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
        }
     });
    */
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
    
    $scope.crvoyageList=[];
    $scope.$watch('translo.crvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transSummary/voyage',newValue).success(function(data) {
                $scope.crvoyageList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
          
            $scope.translo.crvoyage='';
            $scope.crvoyageList=[];
            
        }
     });
    
    
    $scope.transummary={
            vessel:'',
            voyage:'',
            pol:'',
            pod:'',
            email:''
    }
    $scope.transvoyageList=[];
    $scope.$watch('transummary.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyage',newValue).success(function(data) {
                $scope.transvoyageList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.polList=[];
            $scope.transummary.port='';
            $scope.transvoyageList=[];
            $scope.transummary.voyage='';
        }
     });
    
    $scope.polList=[];
    $scope.$watch('transummary.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            
            $http.post('app/transcontdetail/voyageport',newValue).success(function(data) {
                $scope.polList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.polList=[];
            $scope.transummary.port='';
        }
     });
    
    $scope.stackusageid = [];
    $scope.getStockusuageidlist = function(){

        $http.post('app/transSummary/getStackusageid').success(function(response) {
               
            $scope.stackusageidlist = response.stackusageid;
        });
    
        
    };
    $scope.getStockusuageidlist();
    
    $scope.type='search';
    $scope.rowCollection=[];
    $scope.submit=function(){
        $('.LoadingIndicator').show();
        $scope.type='search';
        $scope.translo.shipmentterms ='';
        $scope.translo.pol ='';
        $scope.translo.pod ='';
        $scope.translo.mrnno="";
        if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        if($scope.customer!=undefined){
            $scope.translo.customer =$scope.customer.toString().split(",").join("','");
         }
        $scope.editorEnabled=false;
        $http.post('app/transSummary/list1',$scope.translo).success(function(data) {
            $scope.rowCollection=data.transSummaryDtlBean; 
            $('.LoadingIndicator').hide();
            
          
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
        
    } 
    
    
    // insert via pdf
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadFile = function(element) {

        //console.log("pdf file");
        $scope.pdffile = element.files[0];
        console.log($scope.pdffile);
    };

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadMaterialIssueRecord = function() {
        ngDialog.close();
        var pdffile = $scope.pdffile;
        if (pdffile != null || pdffile != undefined) {
            var fileExtension = pdffile.name;
            var fName = [];
            fName = fileExtension.split(".");
            for (var i = 0; i < fName.length; i++) {
                if (fName[i] == "pdf") {
                    var pdfCheck = fName[1];
                    if (pdfCheck == "pdf") {
                        var frmData = new FormData();
                        frmData.append("file", pdffile);
                        $.ajax({
                            type : "POST",
                            url : "app/transSummary/uploadpdffile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                console.log("result");
                                console.log(result);
                                if (result.success) {
                                    logger.logSuccess("File Uploaded Successfully");
                                    if (result.success) {
                                        $('#exportdown').remove();                                      
                                        $('#excel').append('<a id="exportdown" stype="display:none" href="filePath/' + result.filename + '.xls" download="' + result.filename + '.xls"> </a>');
                                        $("#exportdown").bind('click', function() {
                                        });
                                        $('#exportdown').simulateClick('click');
                                        logger.logSuccess("Exported successfully!");

                                        
                                        /*
                                        $('#excel').append('<div id="exportXl"></div>');
                                        var file = '<a id="tbExcelExport" stype="display:none" href="tempdoc/' + result.filename + '.xls" download="' + result.filename + '.xls"></a>'

                                        $('#exportXl').append(file);
                                        $("#tbExcelExport").bind('click', function() {
                                        });
                                        $('#tbExcelExport').simulateClick('click');
                                        //console.log(exportFilesPath);
                                        console.log(result.fileName);*/

                                    } else {
                                        logger.logError("Failed to export");
                                    }

                                } else {
                                    var invoice = result.port_invoice_no;
                                    logger.logError("The Invoice   "+invoice+"   already Uploaded!!");
                                    //var value = result.message;

                                   // $scope.callDialog($scope, value, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);

                                }

                            }

                        });
                    } else {
                        logger.logError("Please choose .pdf file!!")
                    }
                }

            }
        } else {
            logger.logError("Please choose the DPW Port Invoice!!")
        }

    };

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
    // download portInvoice

    $scope.exportPortInvoice = function() {
        var rotation = $scope.translo.rotation;
        if (rotation != null && rotation != undefined && rotation != '') {
            $http.post('app/transSummary/checkPortRotation', $scope.translo).success(function(response) {

                if (response.success == true) {
                    $http.post('app/transSummary/downloadPortInvoice', $scope.translo).success(function(response) {
                        if (response) {
                            debugger;
                            $("#containerExport").bind('click', function() {
                            });
                            $('#containerExport').simulateClick('click');
                            logger.logSuccess("Exported successfully!");
                        } else {
                            logger.logError("Failed to export");
                        }

                    }).error(function(response) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError("Please Enter the valid DPW Port Invoice OR Rotation No!!");

                }
            });

        } else {
            logger.logError("Please Enter the DPW Port Invoice OR Rotation No!!");

        }
    }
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
    // insert via pdf end

    
    
    

    
    $scope.bulkUpdate=function(){
        $('.LoadingIndicator').show();
        $scope.type='bulkUpdate';
        $scope.translo.shipmentterms ='';
        $scope.translo.pol ='';
        $scope.translo.pod ='';
        $scope.translo.mrnno="";
        if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        if($scope.customer!=undefined){
            $scope.translo.customer =$scope.customer.toString().split(",").join("','");
         }
        $scope.editorEnabled=false;
        $http.post('app/transSummary/list1',$scope.translo).success(function(data) {
            $scope.rowCollection=data.transSummaryDtlBean; 
            $('.LoadingIndicator').hide();
            
          
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
        
    } 
    $scope.tdrsummary=function(){
        var invalid=false;
        var msg="";
        $scope.translo.mrnno="";
        $scope.translo.datafrom='transummary';
        if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        if($scope.customer!=undefined){
            $scope.translo.customer =$scope.customer.toString().split(",").join("','");
         }
        /*     if($scope.translo.shipmentterms == undefined || $scope.translo.shipmentterms == "" || $scope.translo.shipmentterms == null || $scope.translo.shipmentterms =="null"){
            invalid=true;
            msg="Please select Shipment Terms";
        }
     if($scope.translo.vessel ==undefined || $scope.translo.vessel =='' ){
            invalid=true;
            msg="Please select DIS-VESSEL";
        }
       else if($scope.translo.voyage ==undefined || $scope.translo.voyage =='' ){
            msg="Please select DIS-VOYAGE";
            invalid=true;
        }*/
        $('.LoadingIndicator').show();
        if(invalid){
            logger.logError(msg);
        }else{   
            $scope.transummary={
                    vessel:'',
                    voyage:'',
                    pol:'',
                    pod:'',
                    email:''
            }
            $scope.type="tdrsummary";
            $http.post('app/transSummary/transSummary',$scope.translo).success(function(data) {
                $scope.rowCollection=data.transSummaryBean; 
                $('.LoadingIndicator').hide();
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
            
            $http.post('app/transSummary/emails').success(function(data) {
                $scope.transummary.email=data.email; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
            
            
        }
     
    }
    $scope.selectAll=false;
    $scope.checkAll=function(selectAll){
        angular.forEach($scope.rowCollection, function(row, index) {
            row.select= $scope.bulkupdate.selectAll;
            
        });
    }

        $scope.check=function(selectAll){
            
            var obj = $filter('filter')($scope.rowCollection, {
                select : true
            });
            if(obj==undefined || obj.length!=$scope.rowCollection.length){
                $scope.bulkupdate.selectAll=false;
            }else if(obj.length==$scope.rowCollection.length){
                $scope.bulkupdate.selectAll=true;
            }
      
        }
        $scope.bulkupdate ={
            stackusgtype:'FULL',
            typeofactivity:'',
                selectAll:false
        }
        
        $scope.updateActivityType=function(){
            console.log($scope.bulkupdate)
            var obj = $filter('filter')($scope.rowCollection, {
                select : true
            });
            if($scope.bulkupdate.stackusgtype!= 'ONE SIDE ACTIVITY'){
                $scope.bulkupdate.typeofactivity='';
            }
            
            $scope.data={
                    activityType:$scope.bulkupdate.typeofactivity,
                    stackusage:$scope.bulkupdate.stackusgtype,
                    transSummaryDtlBean:obj
            }
            if (obj == '' || obj == undefined || obj.length == 0 ) {
                logger.logError("Please Select Any One entry to update the activity type");
                isValid = false;

            }else if($scope.bulkupdate.stackusgtype == 'ONE SIDE ACTIVITY' && ($scope.bulkupdate.typeofactivity=='' || $scope.bulkupdate.typeofactivity==undefined || $scope.bulkupdate.typeofactivity==null)){
                logger.logError("Please select Activity Type either Discharge/Load");
               
            }            
            else{
          
            $http.post('app/transSummary/updateActType',$scope.data).success(function(data) {
                if(data.success){
                    logger.logSuccess("Activity Type updated successfully");
                    $scope.type='search';
                    $scope.rowCollection=[];
                }else{
                  logger.logError("Error Please Try Again");
                }
                            
               }).error(function(data) {
            logger.logError("Error Please Try Again");
             });
            
            }
        }
        
        $scope.convertStackUsage=function(){
            
            var isValid=true;
            var warningMsg="";
            var selectedList = $filter('filter')($scope.rowCollection, {
                select : true
            });
            if (selectedList == '' || selectedList == undefined || selectedList.length == 0 ) {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }
            if(!isValid){
                logger.logError(warningMsg);
            }else{
            $scope.obj={
                    transSummaryBean:selectedList,
                    transbean:$scope.transummary
            }
            
            $http.post('app/transSummary/insertStackUsage',$scope.obj).success(function(data) {
                if(data.success==true){
                    $scope.type='search';
                    $scope.rowCollection=[];
                    
                    logger.logSuccess(data.message);
                }else{
                    logger.logError(data.message);
                }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
            }
        }
      
        
        $scope.covertingBookingfunc=function(){
            
          
            var pol='';
            var polseq='0';
            var pod='';
            var podseq='0';
            if($scope.transummary.pol.indexOf('-') != -1 ){
                var polarr=$scope.transummary.pol.split("-");
                if(polarr.length>=2){
                    pol=polarr[1];
                    polseq=polarr[0];
                }               
            }
            
            if($scope.transummary.pod.indexOf('-') != -1 ){
                var podarr=$scope.transummary.pod.split("-");
                if(podarr.length>=2){
                    pod=podarr[1];
                    podseq=podarr[0];
                }               
            }
            var isValid = true;
            var warningMsg="";
            if(Number(polseq)>=Number(podseq)){
                warningMsg = "<li> Please select pod sequence should be greater then pol sequence  </li>";
                isValid = false;
            }
            
            var selectedList = $filter('filter')($scope.rowCollection, {
                select : true
            });
            if (selectedList == '' || selectedList == undefined || selectedList.length == 0 ) {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }else{
                angular.forEach($scope.rowCollection, function(row, index) {
                   if(row.select == true && row.shipmentterms =='TBL' && row.bookingexits ==0) {                     
                       
                       var idx=index+1;
                       warningMsg += "<li>Row : "+idx +" T/S Booking not exist .Please add T/S Booking </li>";
                       isValid = false;

                   }else if(row.select == true && row.shipmentterms =='TBL' && row.bookingexits ==1 && row.loadApprove == 'N'){
                       var idx=index+1;
                       warningMsg += "<li>Row : "+idx +" FLS Not approved for previous loading </li>";
                       isValid = false;
                   }
                    
                });
            }
          
            if(!isValid){
                logger.logError(warningMsg);
            }else{
                
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                
                $scope.filename="VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
                $scope.transummary.filename="VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms;
                
                $scope.transummary.email=$scope.transummary.email.trim()
                $scope.obj={
                        transSummaryBean:selectedList,
                        transbean:$scope.transummary
                }
                
                $http.post('app/transSummary/insert',$scope.obj).success(function(data) {
                    if(data.success==true){
                        $scope.type='search';
                        $scope.rowCollection=[];
                        
                        logger.logSuccess(data.message);
                    }else{
                        logger.logError(data.message);
                    }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
            
        }
        
        $scope.findBooking=function(){            
            
            var selectedList = $filter('filter')($scope.rowCollection, {
                bookingexits : 1
            });
            
            $scope.booknotexistsList=selectedList;
            
            ngDialog.openConfirm({template: 'findbookingexist.html',
                scope: $scope //Pass the scope object if you need to access in the template
              }).then(
              );
        }

     $scope.covertingBooking = function(transSummaryForm) {
            
            if (new validationService().checkFormValidity($scope.transSummaryForm)) {
                $scope.covertingBookingfunc();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transSummaryForm.$validationSummary), 5500, 'trustedHtml');
            }
        };
    $scope.pendingallocation=function(){
        $scope.type='search';
        $scope.translo.mrnno="";
        $scope.editorEnabled=false;
        $('.LoadingIndicator').show();
        if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        
     //  
        $http.post('app/transSummary/pendalloca',$scope.translo).success(function(data) {
            $scope.rowCollection=data.transSummaryDtlBean; 
         
            $('.LoadingIndicator').hide();
            
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
        
    
    }
    
    $scope.editdata=function(index){
        $scope["editorEnabled"+index]=true;
      
        $timeout(function() {
          
                $('#validFromDate'+index).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                });
                
           
        }, 2, false);
        

      
        
    
        
    }
    
    $scope.traceDischargeFiling = function() {/*
        $('.LoadingIndicator').show();
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="TraceDischarge"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.translo.filename="TraceDischarge"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
        
            $http.post('app/transSummary/traceDischargeFiling',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
 
        
    */
        

        $('.LoadingIndicator').show();
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="TrackDischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
            
            $scope.translo.filename="TrackDischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
            $scope.translo.mrnno="discharge";
        
            $http.post('app/transSummary/exportCSV',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
 
        
    
    } 
    $scope.traceLoadFiling = function() {/*
        $('.LoadingIndicator').show();
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        if($scope.shipmentterms !=undefined){
        $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
        
        }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        if($scope.customer!=undefined){
            $scope.translo.customer =$scope.customer.toString().split(",").join("','");
         }
        $scope.filename="TraceLoadFiling"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.translo.filename="TraceLoadFiling"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
    
        $http.post('app/transSummary/traceLoadFiling',$scope.translo).success(function(result) {
            $('.LoadingIndicator').hide();
            $('#exportXl').remove();
            $('.test').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');
            
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

    
*/
        

        $('.LoadingIndicator').show();
               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               
               $scope.filename="TrackLoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
               
               $scope.translo.filename="TrackLoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
               if($scope.shipmentterms !=undefined){
                   $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                   }
               if($scope.pol!=undefined){
                   $scope.translo.pol =$scope.pol.toString().split(",").join("','");
                }
               if($scope.pod!=undefined){
                   $scope.translo.pod =$scope.pod.toString().split(",").join("','");
                }
               if($scope.customer!=undefined){
                   $scope.translo.customer =$scope.customer.toString().split(",").join("','");
                }
               $scope.translo.mrnno="load";
               $http.post('app/transSummary/exportLoadlistCSV',$scope.translo).success(function(result) {
                   $('#exportXl').remove();
                   $('.LoadingIndicator').hide();
                   $('.test').append('<div id="exportXl"></div>');
                 var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                       
                          $('#exportXl').append(file);
                          $("#tbExcelExport").bind('click', function() {
                          });
                          $('#tbExcelExport').simulateClick('click');
                   
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
      
           
       
    }
    
    $scope.trackexportTxt = function() {

        $('.LoadingIndicator').show();
 
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            if($scope.shipmentterms!=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="TrackManiFest"+day+""+mon+""+yr+""+n+""+s+""+ms+".txt";
            
            $scope.translo.filename="TrackManiFest"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
            $scope.translo.mrnno="manifest";
            $http.post('app/transSummary/manifestfile',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
 
        
    
    }
    $scope.savedata=function(obj,index){
        
       // obj.exp_arrive_date = $('#exparrive'+index).val();
        
     //   console.log();
      
        $scope["editorEnabled"+index]=false;
        
        
        $scope.type='search';
        $scope.translo.shipmentterms ='';
        $scope.translo.pol ='';
        $scope.translo.pod ='';
        if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            }
        if($scope.pol!=undefined){
            $scope.translo.pol =$scope.pol.toString().split(",").join("','");
         }
        if($scope.pod!=undefined){
            $scope.translo.pod =$scope.pod.toString().split(",").join("','");
         }
        if(obj.stackusgtype == 'ONE SIDE ACTIVITY' && (obj.typeofactivity=='' || obj.typeofactivity==undefined || obj.typeofactivity==null)){
            logger.logError("Please select Activity Type either Discharge/Load");
            $scope["editorEnabled"+index]=true;
            return false;
        }
        if(obj.stackusgtype!= 'ONE SIDE ACTIVITY'){
            obj.typeofactivity='';
        }
        $scope.obj={
                transDtlBean:obj,
                transbean:$scope.translo
        }
        $scope.editorEnabled=false;
        $http.post('app/transSummary/updateETA',$scope.obj).success(function(data) {
            if(data.success){
                $scope.rowCollection=data.transSummaryDtlBean; 
            }else{
              logger.logError(data.message);
            }
          
          
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
    }
    $scope.canceldata=function(index){
        $scope["editorEnabled"+index]=false;
    }
});
   