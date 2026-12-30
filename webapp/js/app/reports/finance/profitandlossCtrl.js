'use strict';
    app.controller('profitAndLossController', function($scope, $rootScope,$http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout)
    		{
        $scope.pl={
        		vslCode: '',
        		vygCode: '',
        		vesselCode: '',
        		voyageCode: '',
                fromDate:'',
                toDate:'',
                company:'',
                groupid:'',
                groupname:'',
                currency:'USD',
                profitcheck:false,
                profitexcheck:false
             }
        $scope.vesselList = [];
    	$scope.voyageList = [];
        $scope.malaysia = false;
        var companyCode = $("#companyCode").val();
        
        $('#pl_fromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        
        $('#pl_toDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

        if(companyCode=='C0029' || companyCode=='C0033'){
            $scope.malaysia = true;
        }else{
            $scope.malaysia= false;
        }

        $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    //$("div[id$='Block']").slideToggle(10);

       
		$scope.resetpi = function() {
			$scope.pl = {

				fromDate: '',
				toDate: '',
				company: '',
				groupid: '',
				groupname: ''
			};
			$scope.cleardata('txtCompanyCode');
			
			$scope.cleardata('vesselListDropdown');
			generateSelectivity('vesselListDropdown');
			$scope.cleardata('voyageListDropdown');
			generateSelectivity('voyageListDropdown');
		};
		
		$scope.getDropdownvalue = function() {
	        $http.get('app/miscellaneousApprove/getVesselList').success(function(datas) {
				$scope.cleardata('vesselListDropdown');
	            $scope.vesselList = datas.vesselList;
	            
	            $timeout(function() {
	                // ADD THIS - init both vessel and voyage on page load
	                $("#vesselListDropdown").multiselect({
	                    maxHeight: 200,
	                    includeSelectAllOption: true,
	                    selectAllText: 'Select All',
	                    enableFiltering: true,
	                    enableCaseInsensitiveFiltering: true,
	                    filterPlaceholder: 'Search',
	                    nonSelectedText: 'None selected'
	                });
	                $("#voyageListDropdown").multiselect({
	                    maxHeight: 200,
	                    nonSelectedText: 'None selected'
	                });
	            }, 200);
	            
	            generateSelectivity('vesselListDropdown');
	            generateSelectivity('voyageListDropdown');
	        });
	    }
	    $scope.getDropdownvalue();
		
	    $scope.$watch('pl.vslCode', function(newValue, oldValue) {
	        if (newValue != '' && newValue != undefined) {
				var vesselCode ="";
				if ($scope.pl.vslCode != '' && $scope.pl.vslCode != null && $scope.pl.vslCode != undefined) {
					var vesselCodelist = $scope.pl.vslCode;
					vesselCode = vesselCodelist.join(",");
				}else {
					$scope.pl.vslCode = "";
				}
				
	            $http.get('app/miscellaneousApprove/getVoyageList?vesselCode=' + vesselCode).success(function(datas) {
					$scope.cleardata('voyageListDropdown');
	                $scope.voyageList = datas.getVoyageList;
	                generateSelectivity('voyageListDropdown');
	            }).error(function(data) {

	            });
	        }
	    });
	    
		$scope.cleardata = function(id) {
			$timeout(function() {
				$("#" + id).multiselect('deselectAll', false);
				$("#" + id).multiselect('updateButtonText');
				$("#" + id).multiselect('rebuild');

			}, 2, false);
		}
        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.from = 0;
            $scope.to = 100;
            $scope.companyGroupList = [];

            var url = 'app/companygroup/companyGroubTableList';
            $http.get(url).success(function(data) {
                
                if (data.success == true) {
                 //   $scope.companyCodes = [];
                    $scope.companyGroupList = $scope.companyGroupList.concat(data.lCompanyGroupBean);
                    $timeout(function () {
                        if ($scope.companyGroupList.length > 0) {
                            $scope.pl.groupid = String($scope.companyGroupList[0].id);
                        }
                    }, 0);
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
                var defaultCompany = datas.find(function(c) { return c.baseCompany === 1; });
                $scope.companyCodes = defaultCompany ? [defaultCompany.id] : (datas.length ? [datas[0].id] : []);
                $timeout(function() {
                    $("#txtCompanyCode option").each(function() {
                        $(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
                    });
                    $("#txtCompanyCode").multiselect('rebuild');
                }, 1000, false);
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }).error(function(datas) {
            });
        };

        $scope.getTranslationList();
        $scope.pl.groupid = $scope.companyGroupList.groupid;
        $scope.pl.groupname = $scope.companyGroupList.groupname;
       if($scope.pl.groupid != '' && $scope.pl.groupid != undefined){
           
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
            	   $("#txtCompanyCode option").each(function() {
            	        $(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
            	    });
            	    $("#txtCompanyCode").multiselect('rebuild');
               
               }, 1000, false);
               $("#multiselect-button").addClass("width_100 input-sm line-height-5");
               }).error(function(datas) {
           }); 
       }
        
        $scope.$watch('pl.groupid', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
               console.log(newValue);
             var url = 'app/companygroup/editDetList?groupId='+newValue;
             $http.get(url).success(function(data) {/*
                 $scope.companyCodes =[];

                 $scope.companyList = data.lCompanyGroupBean;
           
                 
                     var arr=[];
                     angular.forEach($scope.companyList, function(bean, idx) {                           

                         
                         $scope.companyCodes.push($scope.companyList[idx].id);
                     });

                 
                 
                 $("#txtCompanyCode").multiselect({
                     maxHeight: 200,   
                     includeSelectAllOption: true,
                     disableIfEmpty: true,
                     enableCaseInsensitiveFiltering: true,
                     selectAll : true,
                     onDropdownHide: function (event) {
                            
                     }
                   });
            //     var companyList = [];
                 $timeout(function() {
              	   $("#txtCompanyCode option").each(function() {
           	        $(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
           	    });
           	    $("#txtCompanyCode").multiselect('rebuild');
              
              }, 1000, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
               
                
            */}).error(function(data) {
                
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
                $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {/*
                    debugger;           
                    $scope.companyList = datas;    
                    $timeout(function() {
                        $('#txtCompanyCode').multiselect('deselectAll', false);
                        $('#txtCompanyCode').multiselect('updateButtonText');
                        $("#txtCompanyCode").multiselect('rebuild');
                    
                    }, 2, false);
                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                    */}).error(function(datas) {
                }); 
            }
        });
        
        $scope.viewProfitLoss = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            
            $http.post('app/profitloss/generatePLReport',$scope.pl).success(function(datas) {
                debugger;
                $scope.populateProfitAndLossGrid(datas);
                console.log(datas);
                }).error(function(datas) {
            });
        }
        
        $scope.viewProfitLossNew = function(){
        	$scope.pl.profitcheck=true;
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            $scope.pl.profitcheck=true;
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            
            if ($scope.pl.vslCode != '' && $scope.pl.vslCode != null && $scope.pl.vslCode != undefined) {
            	var vesselCodelist = $scope.pl.vslCode;
            	 $scope.pl.vesselCode = vesselCodelist.join(",");
                }

            if ($scope.pl.vygCode != '' && $scope.pl.vygCode != null && $scope.pl.vygCode != undefined) {
                	var voyageCodelist = $scope.pl.vygCode;
                	$scope.pl.voyageCode = voyageCodelist.join(",");
                }
            
            var plReportUrl = ($scope.pl.currency == 'AED') ? 'app/profitloss/generatePLReportNewAed' : 'app/profitloss/generatePLReportNew';
            $http.post(plReportUrl,$scope.pl).success(function(datas) {
                debugger;

                $scope.profitLoss=datas;
                console.log(datas);
                $scope.pl.profitcheck=false;
                }).error(function(datas) {
            });
        }
        
        $scope.exportPLExcel = function(){
        	$scope.pl.profitexcheck=true;
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            
            if ($scope.pl.vslCode != '' && $scope.pl.vslCode != null && $scope.pl.vslCode != undefined) {
            	var vesselCodelist = $scope.pl.vslCode;
            	 $scope.pl.vesselCode = vesselCodelist.join(",");
                }

                if ($scope.pl.vygCode != '' && $scope.pl.vygCode != null && $scope.pl.vygCode != undefined) {
                	var voyageCodelist = $scope.pl.vygCode;
                	$scope.pl.voyageCode = voyageCodelist.join(",");
                }
           
            
            
            $http.post('app/profitloss/exportPLExcel',$scope.pl).success(function(data) {
                if(data){
                    debugger;
                    $("#PLExport").bind('click', function() {
                    });
                    $('#PLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.pl.profitexcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.pl.profitexcheck=false;
                }
                }).error(function(datas) {
            });
        }
        
        
        
        $scope.exportExcelVoyage = function(){
        	$scope.pl.profitexcheck=true;
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            
            if ($scope.pl.vslCode != '' && $scope.pl.vslCode != null && $scope.pl.vslCode != undefined) {
        	var vesselCodelist = $scope.pl.vslCode;
        	 $scope.pl.vesselCode = vesselCodelist.join(",");
            }

            if ($scope.pl.vygCode != '' && $scope.pl.vygCode != null && $scope.pl.vygCode != undefined) {
            	var voyageCodelist = $scope.pl.vygCode;
            	$scope.pl.voyageCode = voyageCodelist.join(",");
            }
//            $http.post('app/profitloss/exportExcelVoyage',$scope.pl).success(function(res) {
//                
//            	
//            	if(res){
//            		$timeout(function() {
//                	
//                    debugger;
//                    $scope.exportExcelVoyageFilename = res.data.data;
//                    //$scope.exportExcelVoyageFilename = data;
//                    $("#PLExportVoyage").bind('click', function() {
//                    });
//                    $('#PLExportVoyage').simulateClick('click');
//                    logger.logSuccess("Exported successfully!");
//                    $scope.pl.profitexcheck=false;
//                    
//            		}, 1500);
//                }else{
//                    logger.logSuccess("Failed to export");
//                    $scope.pl.profitexcheck=false;
//                }
//            
//                }).error(function(datas) {
//            });
            
            $http.post('app/profitloss/exportExcelVoyage', $scope.pl)
            .then(function(res) {

                if (res && res.data && res.data.data) {
                	

                    $scope.exportExcelVoyageFilename = res.data.data;

                    $timeout(function() {
                        document.getElementById('PLExportVoyage').click();
                        logger.logSuccess("Exported successfully!");
                        $scope.pl.profitexcheck = false;
                    }, 500);

                } else {
                    logger.logError("Failed to export.");
                    $scope.pl.profitexcheck = false;
                }

            })
            .catch(function(err) {
                logger.logError("Server error.");
                $scope.pl.profitexcheck = false;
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
        
        
        $scope.AccountClick=function(id,pl) 
        {
            
            $rootScope.id=id;
            $rootScope.pl=pl;
            $scope.screen = "profitAndLoss"
            console.log($rootScope);

            var id1=id;
            var acccode = (id.split(' ')[0]);
            if($scope.pl.groupCode!=null&&$scope.pl.groupCode!=""&&$scope.pl.groupCode==undefined){
                $scope.groupCode=$scope.pl.groupCode;
            }
            $scope.companyId = $scope.pl.company;
            
            if($scope.pl.fromDate!=null&&$scope.pl.fromDate!="")
                {
                $scope.fromDate =$scope.pl.fromDate;
                }
 
            if($scope.pl.toDate!=null&&$scope.pl.toDate!=""&&$scope.pl.toDate!=undefined)
                {
                $scope.toDate = $scope.pl.toDate ;
                }
             
            $scope.subGroupCode=acccode;
            $scope.groupCode=acccode;
           
          /*  $location.path("/reports/finance/generalLedgeraccountgroup");
            window.open(url);*/
           var url='/MARSALINER/#/reports/finance/generalLedgeraccountgroup?companyId='+$scope.companyId+'&subGroupCode='+$scope.subGroupCode+'&fromDate='+$scope.fromDate+'&toDate='+$scope.toDate+'&screen='+$scope.screen;
            window.open(url);
  
        
        }
        
        $scope.populateProfitAndLossGrid = function(cListData){
            debugger;
            $("#plReportGrid").jqGrid({
                data: cListData,
                datatype: "local",
                multiboxonly: true,
                autowidth: true,
                height: '100%',
                rowList: [10,20,30],
                multiselect: true,
                loadonce: true,
                gridview:true,
                colNames:['Group Head Code','Group Head Name','Debit','Credit'],
                colModel:[
                          {name:'groupHeadCode',index:'groupHeadCode', width:350, align:"left",searchoptions:{sopt:['cn']}},
                          {name:'groupHeadName',index:'groupHeadName', width:500, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                          {name:'debitAmount',index:'debitAmount', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'creditAmount',index:'creditAmount', width:350, searchoptions:{sopt:['cn']},hidden:false}
                          ],
                pager: "#plReportGridPage",
                viewrecords: true,
                //caption: 'Profit And Loss List',
                ignoreCase: true,
                subGrid: true,
                subGridOptions: {
                    "plusicon" : 'ui-icon-plus',
                    "minusicon" : 'ui-icon-minus'/*
                    "openicon" : 'fa fa-plus-circle',
                    "reloadOnExpand" : true*/
                },
                

                footerrow: true,

                subGridRowExpanded: function(subgrid_id, row_id) {
                    var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                    pager_id = "p_"+subgrid_table_id;
                    var rowData = jQuery('#plReportGrid').jqGrid ('getRowData', row_id);
                    console.log("rowData:::::::::::SUB GRID::::::::");
                    console.log(rowData);
                    if(rowData.groupHeadCode == 'E')
                        $scope.pl.groupHeadCode='600%'
                    else
                        $scope.pl.groupHeadCode='400%'
                    $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                    $http.post('app/profitloss/generatePLReportDtl',$scope.pl).success(function(dtlData) {
                        debugger;
                        $("#"+subgrid_table_id).jqGrid({
                            datatype: "local",
                            data: dtlData,
                            colNames:['Sub group Code','Sub group Name','Debit','Credit'],
                            colModel:[
                                {name:'groupHeadCode',index:'groupHeadCode', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                {name:'groupHeadName',index:'groupHeadName', width:150, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                {name:'debitAmount',index:'debitAmount', width:50, searchoptions:{sopt:['cn']},hidden:false},
                                {name:'creditAmount',index:'creditAmount', width:50, searchoptions:{sopt:['cn']},hidden:false}
                            ],
                            autowidth: true,
                            height: '100%',
                            pager: pager_id,
                            sortname: 'num',
                            sortorder: "asc",
                            subGrid: true,
                            subGridOptions: {
                                "plusicon" : 'ui-icon-plus',
                                "minusicon" : 'ui-icon-minus'/*
                                "openicon" : 'fa fa-plus-circle',
                                "reloadOnExpand" : true*/
                            },
                          
                            subGridRowExpanded: function(subgridah_id, rowah_id) {
                                debugger;
                                var subgridah_table_id, pagerah_id; subgridah_table_id = subgridah_id+"_t";
                                pagerah_id = "p_"+subgridah_table_id;
                                var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', rowah_id);
                                console.log("rowData:::::::::::AH SUB GRID::::::::");
                                console.log(rowData);
                                $scope.pl.groupHeadCode=rowData.groupHeadCode;
                                console.log($scope.pl);
                                $("#"+subgridah_id).html("<table id='"+subgridah_table_id+"' class='scroll'></table><div id='"+pagerah_id+"' class='scroll'></div>");
                                $http.post('app/profitloss/generatePLReportAHDtl',$scope.pl).success(function(dtlahData) {
                                    debugger;
                                    $("#"+subgridah_table_id).jqGrid({
                                        datatype: "local",
                                        data: dtlahData,
                                        colNames:['Account Head Code','Account Head Name','Debit','Credit'],
                                        colModel:[
                                            {name:'groupHeadCode',index:'groupHeadCode', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                            {name:'groupHeadName',index:'groupHeadName', width:150, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                            {name:'debitAmount',index:'debitAmount', width:50, searchoptions:{sopt:['cn']},hidden:false},
                                            {name:'creditAmount',index:'creditAmount', width:50, searchoptions:{sopt:['cn']},hidden:false}
                                        ],
                                        autowidth: true,
                                        height: '100%',
                                        pager: pager_id,
                                        sortname: 'num',
                                        sortorder: "asc", });                                  
                                    }).error(function(dtlData) {
                                });
                             }                      
                        });
                        
                        
                        }).error(function(dtlData) {
                    });
                 }
            });
            
        }
    });


