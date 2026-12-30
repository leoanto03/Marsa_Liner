
app.controller('bapliecompCtrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService,$timeout,$controller, $stateParams, $window, LoadingSummaryErrorService ) {
    
    $scope.portCode = '';
    $scope.vessel = '';
    $scope.voyage = '';
    $scope.sDate = '';
    $scope.polSeqnce  = '';
    $scope.port = '';
    $scope.isLoading = false;
    $scope.missingCombinedList = [];
    $scope.displayedMissingCont = [];

    
    $scope.getPortList = function(){
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;
        }).error(function(data) {

        });  
    }
    
    

   


    
    $scope.getPortList();
  
    $scope.uploadFile = function(element) {
        $scope.bailefile = element.files[0];
        console.log($scope.bailefile);
    }
    
    $scope.uploaddpsFile = function(element) {
        $scope.dpafile = element.files[0];
        console.log($scope.dpafile);
    }

    $scope.tab='DPA';
    $scope.hideBreadcrumb = true;
    $scope.hideEditIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideUploadIcon=true;
    $scope.uploadFileUpload = function() {
        if($scope.bailefile!=undefined && $scope.bailefile!='' && $scope.dpafile!=undefined && $scope.dpafile!=''){
            if($scope.portCode!=null && $scope.portCode!='' && $scope.portCode!=undefined){
            var frmData = new FormData();
            $('.LoadingIndicator').show();
            
            var bailefile = $scope.bailefile;
            var dpafile = $scope.dpafile;
            frmData.append("bailefile", bailefile);
            frmData.append("dpafile", dpafile);
            frmData.append("port", $scope.portCode.portCode);
            
            $.ajax({
                type : "POST",
                url : "app/Edi/uploadcomparefile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                	$('.LoadingIndicator').hide();
                    if (result.success) {
	            	    $scope.vessel = result.vessel;
	            	    $scope.voyage = result.voyage;
	            	    $scope.sDate = result.sailingDate;
	            	    $scope.port = result.port;
	            	    $scope.polSeqnce = result.polSeq;
	            	    
                        $scope.missingDpaCont=result.missingDpaCont;
                        $scope.missingBaplieCont=result.missingBaplieCont;
                        //ADDED BY SUG
                        $scope.missingDpaList=result.dpaList ||[];
                        $scope.missingBaplieList=result.bapileList ||[];
                        
                    if ($scope.missingDpaList.length == 0 && $scope.missingBaplieList.length == 0){
                    		logger.logSuccess("No differences found. Continue to upload slot message.");
                    	}
                    var mergedMap = {};

                 // 1. Process DPA List
                 $scope.missingDpaList.forEach(function(item) {
                     if (!mergedMap[item.containerId]) {
                         mergedMap[item.containerId] = angular.copy(item);
                    
                         mergedMap[item.containerId].missingInBaplie = (item.missing === true);
                         mergedMap[item.containerId].missingInDpa = false;
                         mergedMap[item.containerId].duplicate = item.duplicate || false;
                     } else {
                       
                         if (item.duplicate) {
                             mergedMap[item.containerId].duplicate = true;
                         }
                     }
                 });

                 // 2. Process BAPLIE List
                 $scope.missingBaplieList.forEach(function(item) {
                     if (!mergedMap[item.containerId]) {
                         mergedMap[item.containerId] = angular.copy(item);
                       
                         mergedMap[item.containerId].missingInDpa = (item.missing === true);
                         mergedMap[item.containerId].missingInBaplie = false;
                         mergedMap[item.containerId].duplicate = item.duplicate || false;
                     } else {
                        
                         if (item.duplicate) {
                             mergedMap[item.containerId].duplicate = true;
                         }
                     }
                 });

                 $scope.missingCombinedList = Object.values(mergedMap);
                        
                      
                    
                    } else {
                    	$scope.isLoading = false;
                        logger.logError(result.message|| "Unable generate file");
                    }

                }

            });
         
            }else{
                logger.logError("Please select port");
            }
            
        }else{
            logger.logError("Please select file");
        }
    }
    
    $scope.loadingSummaryFlow = function () {

        var params = {
            vessel: $scope.vessel,
            voyage: $scope.voyage,
            pol: $scope.polSeqnce + '-' + $scope.port,
            pod: '',
            slot: '',
            stack: '',
            mloName: '',
           // sailingDate: $scope.sDate,
            method: 'AddView'
        };

        // Step 1 → Go to Add screen
        $state.go('app.operations.loading.loadingsummaryAdd', params);
    };

//    
//    $scope.loadingSummaryMethdCall = function(methdName) {
//
//
//        var vessel = $scope.vessel;
//        var voyage = $scope.voyage;
//        var pol = $scope.polSeqnce + '-' +$scope.port;
//        var pod = '';
//        var slot =  '';
//        var stack = '';
//        var mloName = '';
//        var sailingDate = $scope.sDate;
//
//
//    
//
//					
//        switch (methdName) {
//        
//        case 'AddView':
//            $state.go('app.operations.loading.loadingsummaryAdd', ({
//                'vessel' : vessel,
//                'voyage' : voyage,
//                'pol' : pol,
//                'pod' : pod,
//                'slot' : slot,
//                'method' : 'AddView',
//                'stack' : stack,
//                'mloName':mloName,
//            }));
//            break;
//
//        
//        case 'ApproveView':
//            $state.go('app.operations.loading.loadingsummaryApprove', ({
//            	 'vessel' : vessel,
//                 'voyage' : voyage,
//                 'pol' : pol,
//                 'pod' : pod,
//                 'sailingDate' : sailingDate,
//                 'slot' : slot,
//                 'method' : 'ApproveView',
//                 'stack' : stack,
//                 'mloName' : mloName
//            }));
//            break;
//        
//        }
//       
//}
//    
    
    $scope.isAllMatched = function () {
        if (!$scope.missingCombinedList || $scope.missingCombinedList.length === 0) {
            return false;
        }

        return $scope.missingCombinedList.every(function (cont) {
            return !cont.duplicate && !cont.missingInDpa && !cont.missingInBaplie;
        });
    };
    
    $scope.checkAllMatched = function () {
        var remainingIssues = $scope.missingCombinedList.some(function (c) {
            return c.duplicate || c.missingInDpa || c.missingInBaplie;
        });

        if (remainingIssues.length === 0) {
            $scope.missingDpaList = [];
            $scope.missingBaplieList = [];
            logger.logInfo("All differences resolved. Ready for upload.");
        }
    };
    
    function refreshAfterAction(message, isError) {
        $timeout(function () {
            $scope.displayedMissingCont = angular.copy($scope.missingCombinedList);

            $scope.checkAllMatched && $scope.checkAllMatched();

            if (isError) {
                logger.logError(message);
            } else {
                logger.logSuccess(message);
            }
        });
    }



    $scope.mergeToDpa = function(item) {
        var targetId = item.containerId;
        var alreadyFound = false;

        $scope.missingCombinedList = $scope.missingCombinedList.filter(function(obj) {
            if (obj.containerId === targetId) {
                if (!alreadyFound) {
                    obj.duplicate = false;
                    obj.missingInDpa = false;
                    obj.missingInBaplie = false;
                    alreadyFound = true;
                    return true; 
                }
                return false; 
            }
            return true; 
        });

        refreshAfterAction(
                "Container " + targetId + " merged. Duplicates removed.",
                false
            );
    };															

    $scope.deleteFromDpa = function(item) {
        $scope.missingCombinedList = $scope.missingCombinedList.filter(function(obj) {
            return obj !== item;
        });

 
        $scope.displayedMissingCont = angular.copy($scope.missingCombinedList);
        
        refreshAfterAction(
                "Container " + item.containerId + " deleted.",
                true
            );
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
    
    
    $scope.uploadSlotMessage =function(){
        ngDialog.close();
        
//        var requestData = {
//                "vessel": $scope.vessel,
//                "voyage": $scope.voyage,
//                "sailingDate": $scope.sDate,
//                "port": $scope.port,
//                "containerList": $scope.missingCombinedList 
//            };
//                $.ajax({
//                    type : "POST",
//                    url : "app/slotMessage/uploadfile",
//                    data: JSON.stringify(requestData),
//                    contentType: "application/json",
//                    dataType: "json",
//                    success : function(result) {
//                        if(result.success){
//                            logger.logSuccess(result.message);
//                            $location.path("/operations/loading/slotmessage");
//                        }else{
//                            logger.logError(result.message);    
//                        }
//                        
//                        }
//                   
//                });
                
        $scope.mappedSlotMessages = $scope.missingCombinedList.map(function(item) {
            return {
                vessel: item.vessel,
                voyage: item.voyage,
                port: item.port,

                stowage: parseFloat(item.stowage || 0),
                containerNo: item.containerId,          
                size: item.slotsize,                   

                pol: item.pol,
                pod: item.pod,
                weight: parseFloat(item.weight || 0),
                mlo: item.mlo,

                containerType: item.type,
                clas: item.classNo,
                setting: item.temp,
                slotloss: item.slotLoss,

                fpod: item.fpod,
                remarks: item.remarks,
                polSeqNo: item.polSeqNo,
                slot: item.slotAc,
                stack: item.stack,

                sailDate: item.sailingDate,          
                subSlot: item.subSlot,
                vgm: item.vgm,
                unNo: item.unNo,

                signingParty: item.signingParty,
                weightMethod: item.weightMethod,
                refNumber: item.refNo,
                shipmentterm: item.shipmentTerm
            };
        });

                
                $http.post('app/slotMessage/updateSlotMessage', $scope.mappedSlotMessages ).success(function(result) {
                    if (result.message!="") {
                    	logger.logSuccess(result.message);
                      //  $location.path("/operations/loading/slotmessage");
                    } 
                }).error(function(result) {
                    console.log("data" + result);
                    logger.logError(result.message);
                });
          
            
        
    }
});
app.controller('baplieCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window, LoadingSummaryService) {

	
    $scope.ediBean = {
        vessel : '',
        voyage : '',
        pol : ''
    }
    
    $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
        });
    };

    $scope.getVesselList();

	
    LoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList = result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;

        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

    });
    $scope.$watch('ediBean.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.ediBean.voyage = ''
        }
    });
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue.id);
            $scope.getVoyagePort(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.ediBean.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    $scope.getVoyage = function(vesselCode) {
        LoadingSummaryService.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        LoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;
        });

    }
    $scope.getVessel = function(voyageCode) {
        LoadingSummaryService.vessel(voyageCode).then(function(result) {
            $scope.vessel = result.data[0].id;
        });
    }

    $scope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $scope.uploadFileUpload = function() {
        ngDialog.close();
        if($scope.excelfile!=undefined && $scope.excelfile!='' ){
		if ($scope.ediBean.vessel != null && $scope.ediBean.vessel != '' && $scope.ediBean.vessel != undefined) {
			if ($scope.ediBean.voyage != null && $scope.ediBean.voyage != '' && $scope.ediBean.voyage != undefined) {
				if ($scope.ediBean.pol != null && $scope.ediBean.pol != '' && $scope.ediBean.pol != undefined) {
					var excelfile = $scope.excelfile;
        			var fileExtension = excelfile.name;
        			var fName = [];
        			fName = fileExtension.split(".");
        			for (var i = 0; i < fName.length; i++) {
            			if (fName[i] == "edi" || fName[i] == "txt") {
                			var frmData = new FormData();
                			frmData.append("file", excelfile);
                			frmData.append("vessel", $scope.ediBean.vessel);
                			frmData.append("voyage", $scope.ediBean.voyage);
                			frmData.append("pol", $scope.ediBean.pol);
                			$.ajax({
                    			type : "POST",
                    			url : "app/Edi/uploadfile",
                    			data : frmData,
                    			contentType : false,
                    			processData : false,
                    			success : function(result) {
                        			if (result.success) {
                            			$("#tbPdfExport").bind('click', function() {
                                		//alert('clicked');
                            		});
                            		$('#tbPdfExport').simulateClick('click');
                        			} else {
                            			logger.logError("Unable generate file");
                        			}
                    			}
                			});
            			}
        			}
				} else {
       				logger.logError("Please select POL.");
				}
			} else {
       			logger.logError("Please select Voyage.");
			}
		} else {
       		logger.logError("Please select Vessel.");
		}
	
    }
        else{
            logger.logError("Please select file");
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
});

app.controller('InvoiceEDICtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
    
    $scope.invoice='';
    $('#invoice').selectivity({
        ajax : {
            url : 'app/containerInvoice/invoice',
            dataType : 'json',
            minimumInputLength : 3,
            quietMillis : 250,            
            params : function(term, offset) {
                return {
                    invoice : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lContainerInvoiceReportBean,
                    more : (offset + data.lContainerInvoiceReportBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                );
            }
        }
    });
    $('#invoice').on('selectivity-selected', function(obj) {
        $scope.invoice= obj.id;
           
    });
    $scope.submit=function(){
        
  
    $http.post('app/Edi/generateInvoiceEDI',  $scope.invoice).success(function(data) {

        $("#tbPdfExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
    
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
});
app.controller('EDITemplateListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.hideUploadIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/Edi/templateData';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.getTranslationListUtil();

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lEdiBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lEdiBean);

        }
    };
    
    $scope.deleteRow = function(id, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/Edi/delete';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data.success == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result=[];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.id != id) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection=$scope.result;
                    logger.logSuccess(" Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Edi!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Edi!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.add = function(id) {
        $location.path("/EDI/Add");
    }
    $scope.editRowBtn = function(id) {
        $location.path("/EDI/Edit/" + id);
    }
    $scope.GenerateEDI = function(id) {
        $location.path("/EDI/input/" + id);
    }
   
    
});

app.controller('GenerateEdiTemplateController', function($scope, $http,   $filter,  $rootScope, logger,$stateParams,$location) {
    var id = $stateParams.id;
    $scope.tables=[];
    $scope.ediTemplate={
            templateName:'',
            section:'',
            detailData:[]
        };
    
   
     $http.get('app/commonUtility/mlomaster').success(function(datas) {
         $scope.customerlist = datas.commonUtilityBean;
         $('#mloMaster').selectivity({
             items : $scope.customerlist,           
             placeholder : '',
             showSearchInputInDropdown : false
         });
        }).error(function(data) {

        });
    $http.post('app/Edi/generateEdi' , id).success(function(data) { 
          console.log(data);
          if(data.success==true){
              $scope.tables=data.lEdiBean;
              $('#edi').html(data.lEdiBean[0].templateName)
          }else{
              logger.logError("Please try again");
          }
        
         
  }).error(function(data) {
      $location.path('/EDI/List');
  }); 
     
    $scope.cancelTemplate = function() {
        $location.path('/EDI/List');
        };
        
       
        
        $scope.generate= function(){
            
            
            var json={};
            var customer=$('#mloMaster').selectivity('data');
            if(customer!=undefined)
            json["customer"]= customer.id.toString();
            json["invoice"]=$scope.invoice;
            json["func"]=$scope.func;
            json["edi"]= $('#edi').html();
            for(var i=0;i<$scope.tables.length;i++){
                var ediInputTex=$scope.tables[i].ediInputTex;
                var ediInputTexVal=$scope.tables[i].section;      
                if(ediInputTexVal!='' && ediInputTexVal!=undefined && ediInputTexVal!=null)
                json[ediInputTex]=ediInputTexVal;
                else{
                    json[ediInputTex]='';
                }
            }
            
            $scope.ediTemplate.templateName=$scope.templatename;
            $scope.ediTemplate.section='';
            $scope.ediTemplate.detailData=[];
            $scope.ediTemplate.detailData.push(json);
            
            $scope.ediTemplate.id='';
            var ediName=$('#edi').html();
            console.log($scope.ediTemplate);
            $http.post('app/Edi/ediformat',$scope.ediTemplate).success(function(data) {               
                document.getElementById('output').style.display = "block";
                $('#ediformat').val(data.message);
            }).error(function(data) {
                logger.logError("Please try again");
            });
           
        };
        
        $scope.generateInput= function(){          
            
            var json={};
            var customer=$('#mloMaster').selectivity('data');
            if(customer!=undefined)
            json["customer"]= customer.id.toString();
            json["func"]=$scope.func;
            json["edi"]= $('#edi').html();
            json["invoice"]=$scope.invoice;
            for(var i=0;i<$scope.tables.length;i++){
                var ediInputTex=$scope.tables[i].ediInputTex;
                var ediInputTexVal=$scope.tables[i].section;
                
                if(ediInputTexVal!='' && ediInputTexVal!=undefined && ediInputTexVal!=null)
                    json[ediInputTex]=ediInputTexVal;
                    else{
                        json[ediInputTex]='';
                    }
            
               
            }
            document.getElementById('output').style.display = "block";
            $('#ediformat').val(JSON.stringify(json));
            
            
        };
        
        $scope.cancel = function() {
            $location.path("/EDI/List");

        };
        
});
app.controller('EDITemplateAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
    $scope.tables = [];
    $scope.ediTemplate={
            templateName:'',
            section:'',
            detailData:[],
            customerData:''
        
        };

    $scope.edit=false;
    $http.get('app/commonUtility/mlomaster').success(function(datas) {
        $scope.mloMaster = datas.commonUtilityBean;
        $scope.defaultdata = angular.copy($scope.mlomastershortname);
        $('#mloMaster').selectivity({
            items : $scope.mloMaster,
            multiple : true,
            placeholder : ''
        });

    }).error(function(data) {

    });
    

    $http.get('app/Edi/column').success(function(datas) {
        $scope.columnList = datas.lEdiBean;
      

    }).error(function(data) {

    });
    $scope.addTable = function(templatename) {
        var count = $scope.tables.length;
        var rowcount = 0;
        if ($scope.tables.rows != undefined)
            rowcount = $scope.tables.rows.length;

        if (templatename != undefined && templatename != "") {

            var table = {
                name : "table " + count++,
                sectionname : templatename
            };
            table.rows = [ {
                name : "row 0",
                description : "",
                source : "",
                fields : "",
                textval : "",
                mandatory : "",
                length : "",
                alignment_left : "",
                padding_space : "",
                delimiter : "",
                end_delimiter : "",
                prefix : "",
                suffix : "",
                input : "",
                functions : "",
                dateformat : "",
                isDate : "",
                tariff : "",
                transulation : "",
                multiinput : "",
            } ];
            $scope.tables.push(table);
            count = count - 1;
            console.log($scope.tables[count].name);

        } else {
            logger.logError("Please Select Section");

        }

    };

    $scope.addMidTable = function(templatename, table) {
        var count = $scope.tables.length;
        var rowcount = 0;
        if ($scope.tables.rows != undefined)
            rowcount = $scope.tables.rows.length;

        var index = $scope.tables.indexOf(table);
        if (templatename != undefined && templatename != "") {
            var table = {
                name : "mtable " + count++,
                sectionname : templatename
            };
            table.rows = [ {
                name : "row 0",
                description : "",
                source : "",
                fields : "",
                textval : "",
                mandatory : "",
                length : "",
                alignment_left : "",
                padding_space : "",
                delimiter : "",
                end_delimiter : "",
                prefix : "",
                suffix : "",
                input : "",
                functions : "",
                dateformat : "",
                isDate : "",
                tariff : "",
                transulation : "",
                multiinput : "",
            } ];
            // $scope.tables.push(table);
            console.log($scope.tables.join());
            $scope.tables.splice(index, 0, table);
            console.log($scope.tables.join());

        } else {
            logger.logError("Please Select Section");
        }

    };

    $scope.removeSection = function removeSection(table) {

        var index = $scope.tables.indexOf(table);
        if (index !== -1) {
            $scope.tables.splice(index, 1);
        }
    };
    $scope.removeRow = function removeRow(table,row) {
        var length=$scope.tables.length;
        for(var i=0;i<length;i++){
            var tablename=$scope.tables[i].name; 
            if(tablename==table.name){
                var test=$scope.tables[i].rows;
                  var index = test.indexOf(row);
                  if (index !== -1) {
                      test.splice(index, 1);
                  }
            }
        }
        
        
      };
    $scope.addRow = function(table) {

        var count = table.rows.length;
        table.rows.push({
            name : "row " + count++,
            description : "",
            source : "",
            fields : "",
            textval : "",
            mandatory : "",
            length : "",
            alignment_left : "",
            padding_space : "",
            delimiter : "",
            end_delimiter : "",
            prefix : "",
            suffix : "",
            input : "",
            functions : "",
            dateformat : "",
            isDate : "",
        });
    };

    $scope.change = function(test, rowname, tablename) {

        if (test == "Static Content") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "none";
            document.getElementById(tablename + "Text" + rowname).style.display = "block";
            document.getElementById(tablename + "func" + rowname).style.display = "none";

        } else if (test == "Database View") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "block";
            document.getElementById(tablename + "Text" + rowname).style.display = "none";
            document.getElementById(tablename + "func" + rowname).style.display = "none";

        } else if (test == "Function") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "none";
            document.getElementById(tablename + "Text" + rowname).style.display = "none";
            document.getElementById(tablename + "func" + rowname).style.display = "block";

        }

    };
    
    $scope.save= function(){
        if($scope.templatename!=undefined && $scope.templatename!=""){
        $scope.ediTemplate.templateName=$scope.templatename;
        $scope.ediTemplate.section='';
        $scope.ediTemplate.detailData=$scope.tables;
        var myJsonString = JSON.stringify($scope.customername);
        console.log(myJsonString);
        $scope.ediTemplate.customerData= $('#mloMaster').selectivity('data');
       
        console.log( $scope.ediTemplate.detailData);
         console.log($scope.ediTemplate);
         $http.post('app/Edi/add',$scope.ediTemplate).success(function(data) {
             logger.logSuccess("Data Save Successfully");
             $location.path('/EDI/List');

        }).error(function(data) {
            $location.path('/EDI/List');
        });
        }
        else{
              logger.logError("Please enter required  fields");
        }
        console.log($scope.tables);
    };
    
    $scope.cancel = function() {
        $location.path("/EDI/List");

    };

});

app.controller('EDITemplateEditCtrl', function($scope,$stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
    
$scope.edit=true;
    $scope.tables = [];
    $scope.ediTemplate={
            id:'',
            templateName:'',
            section:'',
            detailData:[],
            customerData:''
        
        };
    
    var id = $stateParams.id;
    
    $http.get('app/commonUtility/mlomaster').success(function(datas) {
        $scope.mloMaster = datas.commonUtilityBean;
        $scope.defaultdata = angular.copy($scope.mlomastershortname);
        $('#mloMaster').selectivity({
            items : $scope.mloMaster,
            multiple : true,
            placeholder : ''
        });
        $http.get('app/Edi/column').success(function(datas) {
            $scope.columnList = datas.lEdiBean; 
        $http.post('app/Edi/edit', id).success(function(data) {
            edittabledata=data.lEdiBean[0];
           
            $scope.templatename=edittabledata.templateName;
              $scope.tables=edittabledata.detailData;
              $('#mloMaster').selectivity('val',edittabledata.customerData);
              $scope.counter = $scope.tables.length;
              $http.get('app/Edi/column').success(function(datas) {
                  $scope.columnList = datas.lEdiBean; 
                   for(var i=0;i<$scope.tables.length;i++){
                          for(var j=0;j<$scope.tables[i].rows.length;j++){
            console.log($scope.tables[i].rows[j].source+","+$scope.tables[i].rows[j].name+","+$scope.tables[i].name)
                              $scope.change($scope.tables[i].rows[j].source,$scope.tables[i].rows[j].name,$scope.tables[i].name);
                             }
                          
                         }
              }).error(function(data) {

              });
                }).error(function(data) {

                });
              
              
       }).error(function(data) {
        
       }); 
        
    }).error(function(data) {

    });
    

   

   
    $scope.removeSection = function removeSection(table) {

        var index = $scope.tables.indexOf(table);
        if (index !== -1) {
            $scope.tables.splice(index, 1);
        }
    };
    $scope.removeRow = function removeRow(table,row) {
        var length=$scope.tables.length;
        for(var i=0;i<length;i++){
            var tablename=$scope.tables[i].name; 
            if(tablename==table.name){
                var test=$scope.tables[i].rows;
                  var index = test.indexOf(row);
                  if (index !== -1) {
                      test.splice(index, 1);
                  }
            }
        }
        
        
      };
      
      $scope.addRow = function(table) {
         
          var count =table.rows.length;
        table.rows.push({name: "row " + count++,description:"",
            source:"",
            fields:"",
            textval:"",
            mandatory:"",
            length:"",
            alignment_left:"",
            padding_space:"",
            delimiter:"",
            end_delimiter:"",
            prefix:"",
            suffix:"",
            input:"",
            functions:"",
            dateformat:"",
            isDate:"",
           });
      };
      $scope.addTable = function(templatename) {
          console.log($scope.tables);
          var count=$scope.tables.length;
          if(templatename!=undefined && templatename!=""){      
          var table = {name: "table " + count++,sectionname:templatename};
          table.rows = [{name: "row 0",
                    description:"",
                    source:"",
                    fields:"",
                    textval:"",
                    mandatory:"",
                    length:"",
                    alignment_left:"",
                    padding_space:"",
                    delimiter:"",
                    end_delimiter:"",
                    prefix:"",
                    suffix:"",
                    input:"",
                    functions:"",
                    dateformat:"",
                    isDate:"",
                    }];
            $scope.tables.push(table);
        
          }
          else{
              logger.logError("Please Select Section");
              
          }
          console.log($scope.tables);

      };
      
      $scope.addMidTable = function(templatename,table) {
          var count=$scope.tables.length;
          var index = $scope.tables.indexOf(table);
          if(templatename!=undefined && templatename!=""){      
        var table = {name: "mtable " + count++,sectionname:templatename};
        table.rows = [{name: "row 0",
                    description:"",
                    source:"",
                    fields:"",
                    textval:"",
                    mandatory:"",
                    length:"",
                    alignment_left:"",
                    padding_space:"",
                    delimiter:"",
                    end_delimiter:"",
                    prefix:"",
                    suffix:"",
                    input:"",
                    functions:"",
                    dateformat:"",
                    isDate:"",
                    }];
            //$scope.tables.push(table);
            console.log( $scope.tables.join());
            $scope.tables.splice(index, 0, table);
            console.log( $scope.tables.join());
       
          }
          else{
              logger.logError("Please Select Section");
          }

      };
      
    $scope.change = function(test, rowname, tablename) {

        if (test == "Static Content") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "none";
            document.getElementById(tablename + "Text" + rowname).style.display = "block";
            document.getElementById(tablename + "func" + rowname).style.display = "none";

        } else if (test == "Database View") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "block";
            document.getElementById(tablename + "Text" + rowname).style.display = "none";
            document.getElementById(tablename + "func" + rowname).style.display = "none";

        } else if (test == "Function") {
            document.getElementById(tablename + "Fields" + rowname).style.display = "none";
            document.getElementById(tablename + "Text" + rowname).style.display = "none";
            document.getElementById(tablename + "func" + rowname).style.display = "block";

        }

    };
    
    $scope.save= function(){
        if($scope.templatename!=undefined && $scope.templatename!=""){
        $scope.ediTemplate.templateName=$scope.templatename;
        $scope.ediTemplate.section='';
        $scope.ediTemplate.detailData=$scope.tables;
        var myJsonString = JSON.stringify($scope.customername);   
        $scope.ediTemplate.customerData= $('#mloMaster').selectivity('data');
        $scope.ediTemplate.id=id;
      
         $http.post('app/Edi/update',$scope.ediTemplate).success(function(data) {
             logger.logSuccess("Data Save Successfully");
             $location.path('/EDI/List');

        }).error(function(data) {
            $location.path('/EDI/List');
        });
        }
        else{
              logger.logError("Please enter required  fields");
        }
      
    };
    
    $scope.cancel = function() {
        $location.path("/EDI/List");

    };


    
});

app.factory('LoadingSummaryService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        vessel : function(voyageCode) {
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});