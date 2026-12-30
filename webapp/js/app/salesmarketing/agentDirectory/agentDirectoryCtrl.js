'use strict';
app.controller('agentDirectoryCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window) {
    $scope.showExcel = true;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.agentList = [];
    $scope.itemsByPage = 150;

console.log("loading")
    // Fetch the agent list from the server
    $scope.getList = function() {
        var url = 'agentService/agentDirectory/agentList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).then(function(response) {
            if (response.data.success && !utilsService.isUndefinedOrNull(response.data.agentList)) {
                $scope.agentList = response.data.agentList;
                console.log("Agent list retrieved:", $scope.agentList);
                sharedProperties.setObject($scope.emptyObject);
            }
        }, function(error) {
            logger.logError("Error retrieving agent list. Please try again.");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    // Initial call to fetch the agent list
    $scope.getList();

    // File upload functionality
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template: 'fileModal',
            scope: $scope
        });
    };

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
    
    $scope.uploadFile = function(element) {
        $scope.$apply(function() {
            $scope.excelfile = element.files[0];
        });
    };

    $rootScope.uploadAgentFile = function(actionFlag) {
	ngDialog.close();
        if (!$scope.excelfile) {
            logger.logError("No file selected.");
            return;
        }

        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);
        frmData.append("actionFlag",actionFlag);
        $.ajax({
            type: "POST",
            url: "agentService/agentDirectory/uploadfile", // Update the URL to match your backend endpoint
            data: frmData,
            contentType: false,
            processData: false,
            success: function(result) {
                if (result.success) {
                    logger.logSuccess(result.message);
                    $scope.getList();
                } else {
                    logger.logError(result.message);
                    $scope.getList();
                }
            },
            error: function() {
                logger.logError("File upload failed.");
            }
        });
    };

    // Edit functionality    
    $scope.editRow = function(agentItem) {
    console.log(agentItem);
    $location.url('/customerservicedepartment/agentDirectory/edit?agentCode='+agentItem.agentCode);
};


    $scope.downloadFileNew=function(){
        $("#tbbulkExportNew").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExportNew').simulateClick('click');
    }
// Export to Excel functionality
	$scope.excel = function() {
		$http.post("agentService/agentDirectory/generateExcel").success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/AgentDirectory.xlsx" download="AgentDirectory.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(result) {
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
    // Export to Excel functionality
/*    $scope.exportToExcel = function() {
        var url = 'agentService/agentDirectory/exportExcel';
        $window.location.href = url;
    };*/
});



app.controller('agentDirectoryEditCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window) {
    $scope.AgentData = {};
    $scope.portList=[];
    
    $http.get('app/reportBuilder/getPortData').success(function(datas) {
            $scope.portList = datas.lReportBuilderBean;           
        }).error(function(data) {

        });
        
        
    if ($location.search().agentCode != undefined) {
        var url = 'agentService/agentDirectory/editAgent?agentCode=' + $location.search().agentCode;
        $http.get(url).success(function(data) {
            console.log("edit data");
            console.log(data);
            $scope.AgentData = data;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $location.path("customerservicedepartment/agentDirectory");
     };

    $scope.update = function(agentForm, obj) {
        var isValid = true;
         if (utilsService.isUndefinedOrNull(obj.emailId) || obj.emailId.trim() === '') {
        logger.logError('Email ID is required.');
        isValid = false;
    } else if (!$scope.checkMail(obj.emailId)) {
        logger.logError('Please Enter a valid email ID.');
        isValid = false;
    }
    
       if (utilsService.isUndefinedOrNull(obj.contactNumber) || obj.contactNumber.trim() === '') {
        logger.logError('Mobile number is required.');
        isValid = false;
    } else if (!$scope.isValidContactNumber(obj.contactNumber)) {
        logger.logError('Please Enter a valid mobile number.');
        isValid = false;
    }

        if (isValid) {
            $http.post('agentService/agentDirectory/updateAgent', obj).success(function(result) {
                console.log(result);
                if (result.success) {
                    logger.logSuccess('Updated Successfully');
                    $location.path("customerservicedepartment/agentDirectory");
                } else {
                    logger.logError('Not Updated');
                }
            });
        }
    };

    $scope.checkMail = function(emailIds) {
        var ids = [];
        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
        var isValid = true;
        if (emailIds.indexOf(',') != -1) {
            ids = emailIds.split(',');
            for (var index in ids) {
                if (!regex.test(ids[index])) {
                    isValid = false;
                    break;
                }
            }
        } else {
            isValid = regex.test(emailIds);
        }
        return isValid;
    };
    
    /*$scope.isValidContactNumber = function(contactNumber) {
    if (contactNumber == null || contactNumber.trim() === '') {
        return true; // Allow empty numbers
    }
    // Trim and clean the contact number string
    contactNumber = contactNumber.trim().replace(/\s+/g, '');
    // Comprehensive regex pattern for contact number validation
    var regex = /^(\\+?\d{1,3}[-\s]?)?(\d{6,15})([-\s]?\d+)?$/;
    console.log("Validating contact number: [" + contactNumber + "]");
    return regex.test(contactNumber);
};*/

/*$scope.isValidContactNumber = function(contactNumber) {
    if (contactNumber == null || contactNumber.trim() === '') {
        return true; // Allow empty numbers
    }
    // Trim and clean the contact number string
    contactNumber = contactNumber.trim().replace(/\s+/g, '');
    // Remove any non-printable characters
    contactNumber = contactNumber.replace(/[^\x20-\x7E]/g, '');
    // Comprehensive regex pattern for contact number validation
    var regex = /^(\\+?\d{1,3}[-\s]?)?(\d{6,15})([-\s]?\d+)?$/;
    console.log("Validating contact number: [" + contactNumber + "]");
    return regex.test(contactNumber);
};*/

$scope.isValidContactNumber = function(contactNumber) {
    if (contactNumber == null || contactNumber.trim() === '') {
        return true; // Allow empty numbers
    }
    // Trim and clean the contact number string
    contactNumber = contactNumber.trim().replace(/\s+/g, '');
    // Check for alphabetic characters
    var alphabetRegex = /[a-zA-Z]/;
    if (alphabetRegex.test(contactNumber)) {
        console.log("Contact number contains alphabetic characters: [" + contactNumber + "]");
        return false; // Contains alphabetic characters
    }
    return true; // No alphabetic characters found
};

});


