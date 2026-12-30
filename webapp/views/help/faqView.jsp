<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<style>
.ngdialog-content{
width: 50% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	 <%@include file="/views/layout/panel-header.jsp"%>	 	
		<div class="panel-body">
		  <form name="faqForm" class="form-horizontal">
		  	<input type="hidden" value="${form_code}" id="faq_form_code_id">
			 	<div class="table-responsive">
			    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
			     <thead class="dataTables-Main-Head">
			      <tr>
			      	<th class="width_1"></th>
			      	<th class="width_1 visible-left">Sl No.</th>
			      	<th class="width_10">Frequently Asked Questions</th>
			      	<th class="width_1">Actions</th>
			      </tr>
			     </thead>
			     <tbody class="dataTables-Main-Body"  ng-repeat="(trIndex, row) in displayedCollection">
			      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
			       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
			       <td class="width_1 visible-left" ng-bind="row.faqSlNo"></td>
			       <td class="width_10">
			       			<label class="col-md-1 control-label pull-left">Q:</label>
			       		<div class="col-xs-12">			       			
				       		<textarea class="form-control input-sm  pull-left resize-vertical" rows="2" cols="3" 
							   	id="txtFaqQues{{trIndex}}" ng-model="row.faqQuestion" resize="vertical" maxlength="100"></textarea>
						</div>
						<label class="col-md-1 control-label">Ans:</label>
			       		<div class="col-xs-12">
			       			<textarea class="form-control input-sm resize-vertical" rows="2" cols="3" 
						   	id="txtFaqAnswer" ng-model="row.faqAnswer" resize="vertical" maxlength="2000"></textarea>
						</div>
			       </td>
			       <td class="width_1 v-middle">
			       	 <span>
			          <i class="fa  fa-save text-success text" data-ng-click="update(row)"></i>
			         </span>
			         <span>
			          <i class="fa  fa-trash-o text-danger-dker text" data-ng-click="deleteWiki(row)"></i>
			         </span>
			       </td>
			      </tr>
			     </tbody>
			    </table>
			     <div class="padding-right-5" id="AddOrRmvebtn">
			           <button ng-click="addFAQRow(displayedCollection)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
			            <i class="fa fa-plus"></i>
			           </button>
			           <button ng-click="removeFAQRow(displayedCollection)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
			            <i class="fa  fa-trash-o"></i>
			           </button>
			      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
			   </div>
		  	<footer class="panel-footer">
		    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
		   </footer>
		    	<!-- <div class="row book-widget-row">
			     	
			     	<div class="col-sm-12 col-lg-12 col-md-12" ng-repeat="objItem in displayedCollection">
					    <div class="col-sm-2">
					    	<div class="form-group">
					    		<label ng-bind="objItem.faqSlNo"></label>						    			        	
					    	</div>
					    </div>
					    <div class="col-sm-8">
					    	<div class="form-group">
					    		<label class="col-md-1 control-label">Q:</label>
						        <div class="col-md-9">
						        	<textarea class="form-control input-sm resize-vertical" rows="3" cols="5" 
						          	id="txtFaqAnswer" ng-model="objItem.faqQuestion" resize="vertical"></textarea>
						        </div>
					     	</div>
					    	<div class="form-group">
					    		<label class="col-md-1 control-label">Ans:</label>
						        <div class="col-md-9">
						        	<textarea class="form-control input-sm resize-vertical" rows="3" cols="8" 
						          	id="txtFaqAnswer" ng-model="objItem.faqAnswer"></textarea>
						        </div>
					     	</div>
					    </div>
				    </div>
			  	</div> /row -->
			  <!-- <iframe title='FAQ' class='' 
		        width='900' height='550' src='assets/faq/Feedertech_FAQs.pdf'
		         allowfullscreen='true' frameborder='0' align="center"></iframe> -->
			</form>
		</div> <!-- /panel-body -->
	</div> <!-- /panel, panel-default -->
</div>
<script type="text/ng-template" id="faqModal">
<div class="modal-header"> Frequently Asked Questions </div>
<div class="row">
<div class="width_90 m-n-auto">
		<iframe title='FAQ' class='' 
	        width='900' height='550' src='assets/faq/Feedertech_FAQs.pdf'
	         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>  
<script type="text/ng-template" id="deleteModal">
<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>