<style>

.inactive {
    color: red !important;
    
}

.bgactive {
    background-color:lightblue;
 
}

#myDIV {
	width: 100%;
	height: 40px;
	background-color: #27c24c21;
	border: 3px dashed blue;
	border-color: green;
	text-align: center;
	color: green;
	font-size: 15px;
	font-family: Arial, Helvetica, sans-serif;
	margin-top: 5px;
}
 
</style>


<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="panel panel-default">
   <div class="form-body form-horizontal">
		<div class="row m-t-sm">
		<div class="col-sm-12 col-md-12 col-lg-12">
	<!-- 		<div class="col-sm-12 col-md-3 col-lg-3 ">
		
		    <div class="form-group">
        <label class="col-md-5 control-label">JV No</label>
        <div class="col-md-7">
     <div id="jvCode" class="selectivity-input example-input selectivity-slot jvCode" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="validFromDate"></div>     
        </div>
       </div> 
       </div> -->

		<div id="myDIV">
			<h4>Supporting file upload is mandatory in manual JV / Bulk
			 JV generation. If the file is not uploaded then the system will highlight the color on the List page</h4>
		</div>
		<br>
		
      <div class="col-sm-12 col-md-3 col-lg-3 ">
       
       		    <div class="form-group">
        <label class="col-md-5 control-label">From JV No</label>
        <div class="col-md-7">
     <div id="jvCode1" class="selectivity-input example-input selectivity-slot jvCode" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="validFromDate"></div>  
     
        </div>
        </div>
        </div>
        <div class="col-sm-12 col-md-3 col-lg-3 ">
            <div class="form-group">
        <label class="col-md-5 control-label">To JV No</label>
        <div class="col-md-7">
     <div id="jvCode2" class="selectivity-input example-input selectivity-slot jvCode" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="validFromDate"></div>  
     
        </div>
       </div>
			
			</div>
			<div class="col-sm-12 col-md-6 col-lg-6">
					<button class="btn btn-primary" type="button"
					data-ng-click="bulk(jvcode1,jvCode2 );">
					Bulk Print
				</button>
								
			<button class="btn btn-info" type="button"
					data-ng-click="viewDraft();">
					View Draft Lists
			</button>	
			
			<button class="btn btn-primary" type="button"
						data-ng-click="getJVListAll();">
						View All Records
					</button>
					
					<button class="btn btn-info" type="button" ng-if="(userDetails.userId =='M001' && userDetails.companyCode=='C0001') || (userDetails.userId =='M018' && userDetails.companyCode=='C0001') || (userDetails.userId =='M003' && userDetails.companyCode=='C0001') || (userDetails.userId =='M022' && userDetails.companyCode=='C0001') || (userDetails.userId =='M008'  && userDetails.companyCode=='C0001') || (userDetails.userId =='E437'  && userDetails.companyCode=='C0001') || (userDetails.userId =='E699'  && userDetails.companyCode=='C0028') || (userDetails.userId =='E739'  && userDetails.companyCode=='C0029')"
					data-ng-click="PendingApprovalList();">
					Pending Approval List
			</button>	
			<button class="btn btn-info" type="button" ng-if="(userDetails.userId =='M001' && userDetails.companyCode=='C0001') || (userDetails.userId =='E956' && userDetails.companyCode=='C0001') || (userDetails.userId =='E1062' && userDetails.companyCode=='C0001') || (userDetails.userId =='E108'  && userDetails.companyCode=='C0001') || (userDetails.userId =='E1140'  && userDetails.companyCode=='C0001') || (userDetails.userId =='E1069'  && userDetails.companyCode=='C0001')"
					data-ng-click="closuremodulejv()" style="background-color: yellow;color: black !important;">
					Closure JV
			</button>	
					
					
			</div>
		<%-- 	<div class="col-sm-12 col-md-9 col-lg-9 ">
				<button class="btn btn-primary" type="button"
					data-ng-click="copyJournalVoucher(jvcode);">
					Copy JV
				</button>
				<button class="btn btn-primary" type="button"
					data-ng-click="bulk(jvcode1,jvCode2 );">
					Bulk Print
				</button>
				<security:authorize access="hasRole('${form_code}_${approve}')">
					<button class="btn btn-primary" type="button"
						data-ng-click="reverseJV();">
						Reverse JV
					</button>
				</security:authorize>
				
			<button class="btn btn-info" type="button"
					data-ng-click="viewDraft();">
					View Draft Lists
			</button>
			</div> --%>
		</div>
		<div class="col-sm-12 col-md-12 col-lg-12">
         <div class="col-sm-12 col-md-3 col-lg-3">
	 <div ng-show="userDetails.userId=='M001' || userDetails.userId=='E108' || userDetails.userId=='M022'|| userDetails.userId=='M018' || userDetails.userId=='M008' || userDetails.userId=='E882' || userDetails.userId=='E1252'|| userDetails.userId =='E1062'">
		    <div class="form-group" >
        <label class="col-md-5 control-label">JV No</label>
        <div class="col-md-7" >
     <div id="jvCode" class="selectivity-input example-input selectivity-slot jvCode" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="validFromDate"></div>     
        </div>
       </div> 
       </div>
        
       </div>
       
       
         <div class="col-sm-12 col-md-3 col-lg-3">
       <button class="btn btn-primary" type="button"
					data-ng-click="copyJournalVoucher(jvcode);" ng-if="userDetails.userId=='M001' || userDetails.userId=='M022' || userDetails.userId=='M018' || userDetails.userId=='M008' || userDetails.userId=='E437' || userDetails.userId=='E882' || userDetails.userId=='E1252'">
					Copy JV
				</button>
				<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>	
					<!-- <button class="btn btn-primary" type="button"
						data-ng-click="reverseJV();" ng-if="userDetails.userId !='E453' && userDetails.userId !='E487' && userDetails.userId !='E880' &&
			userDetails.userId !='E755' && userDetails.userId !='E756' && userDetails.userId !='E766' &&
			userDetails.userId !='E785' && userDetails.userId !='E788' && userDetails.userId !='E831'">
						Reverse JV
					</button> -->
					
					
					<button class="btn btn-primary" type="button"
						data-ng-click="reverseJV();" ng-if="userDetails.userId=='M001' || userDetails.userId=='M022' || userDetails.userId=='M018' || userDetails.userId=='M008' || userDetails.userId=='E437' || userDetails.userId=='E882' || userDetails.userId=='E1252' || userDetails.userId =='E1062'">
						Reverse JV
					</button>
					
					<button class="btn btn-primary" type="button"

								data-ng-click="recurringJV(jvcode);">Recurring  JV</button>
 
					
					
					
				<%-- </security:authorize> --%>
				</div>
				
				
				
				<div class="col-sm-12 col-md-3 col-lg-3" >

   <fieldset>     
   <div>
 <div class="form-group">
        <label class="col-md-5 control-label">Find JV No </label>
        <div class="col-md-7">
     <div id="jvcode" class="selectivity-input example-input selectivity-slot jvcode" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="jvcode"></div>     
        </div>
        </div> 
        </div> 
         </fieldset>
        </div>
			   <div class="col-sm-12 col-md-3 col-lg-3" style="padding-right:6%">
			<button class="btn btn-primary" type="button"
					data-ng-click="jvsearch();">
					Search
				</button>
					</div>	
           
				
      
     

				
			</div>
					
	       
				
	
	
		<div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
      <span> &nbsp;&nbsp;&nbsp; * By Default List displays only <b>Last 3 Months records</b>.To view All records click <b>"View All Records"</b> button</span><br>
     </div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <th class="sorting" st-sort="jvNumber">JV Number</th>
       <th class="sorting" st-sort="voucherDate1">JV Date</th>
       <th class="sorting" st-sort="narration">Narration</th>
       <th class="sorting text-right" st-sort="bcDebit">BC Amount</th>
       <th class="sorting text-right" st-sort="tcDebit">TC Amount</th>
       <th class="sorting" st-sort="createdby">Prepared By</th>
       <th class="sorting" st-sort="approvedby">Approved By</th>
       <th class="sorting" st-sort="narration">Reversed For</th>
       <th class="">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
      <td cs-select="objTranslationItem" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') "></td>
       <td cs-select="objTranslationItem" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'"></td>
       

        <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">  
               <span ng-if="objTranslationItem.urIsView=='t'"><a ng-click="view(objTranslationItem.jvNumber)"> 
		             <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span font-blue">{{objTranslationItem.jvNumber}}</span>
		         </a></span>
		      <span ng-if="objTranslationItem.urIsView=='f'">
		      <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span">{{objTranslationItem.jvNumber}}</span>
		      </span>   
		</td>
		
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">  
               <span ng-if="objTranslationItem.urIsView=='t'"><a ng-click="view(objTranslationItem.jvNumber)"> 
		             <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span font-blue">{{objTranslationItem.jvNumber}}</span>
		         </a></span>
		      <span ng-if="objTranslationItem.urIsView=='f'">
		      <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span">{{objTranslationItem.jvNumber}}</span>
		      </span>   
		</td>
       
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.dataOfIssue}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.dataOfIssue}}</td>
       
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') "> <span tooltip="{{objTranslationItem.narration}}">{{objTranslationItem.narration}}</span></td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'"> <span tooltip="{{objTranslationItem.narration}}">{{objTranslationItem.narration}}</span></td>

       <td class="text-right" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.bcDebit | number:2}}</td>
       <td class="text-right" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.bcDebit | number:2}}</td>

       <td class="text-right" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.tcDebit | number:2}}</td>
       <td class="text-right" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.tcDebit | number:2}}</td>

       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.createdBy}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.createdBy}}</td>
       
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.approvedby}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.approvedby}}</td>
       
              <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO') ">{{objTranslationItem.reversedfor}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.reversedfor}}</td>
      <!--   -->
      
	<td class="td-actions text-center"  ng-if = "(objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">
		<a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> 
		<span ng-if="objTranslationItem.fileexist==true" data-ng-click="downloadZip(objTranslationItem.jvNumber)"
			  id="{{objTranslationItem.jvNumber}}" title="download" class="glyphicon glyphicon-download-alt"
			  style="cursor: pointer; color: orange;"></span> 
	   <security:authorize  access="hasRole('${form_code}_${modify}')">
	<span ng-if="objTranslationItem.urIsEdit=='true'"> 
	<i class="fa  fa-pencil text-success text" data-ng-click="editedJournalVoucher(objTranslationItem.jvNumber,$index)"></i></span>
	</security:authorize> 
	<security:authorize access="hasRole('${form_code}_${delete}')">
	    <span ng-if="objTranslationItem.delete ==true">
	 
			<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.jvNumber,$index)"></i></span>
	</security:authorize>
	</td>
	
	<td class="td-actions text-center" 	data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">
		<label>File yet not upload</label>
		<security:authorize  access="hasRole('${form_code}_${modify}')">
	<span ng-if="objTranslationItem.urIsEdit=='true'"> 
	<i class="fa  fa-pencil text-success text" data-ng-click="editedJournalVoucher(objTranslationItem.jvNumber,$index)"></i></span>
	</security:authorize> 
	<security:authorize access="hasRole('${form_code}_${delete}')">
	    <span ng-if="objTranslationItem.delete == true">
	   
			<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.jvNumber,$index)"></i></span>
	</security:authorize>
	</td>
	
	</tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  
 </div>
</div>
 <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Uploading...</div></div></div>
 </div>
</div>
<script type="text/ng-template" id="fileModal">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadPIFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a href="assets/docs/JOURNAL_VOUCHER_UPLOAD.xlsx" class="control-label">Download sample excel file</a>
 <button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>