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
   		<div class="panel panel-default" style="height: 768px;">
	    	<div class="panel-body float-left padding-0">  	
			   	<form name="faqForm" class="form-horizontal">
				  	<input type="hidden" value="${form_code}" id="wiki_form_code_id">
				 	<div class="table-responsive">
						<table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
					     <thead class="dataTables-Main-Head">
					      <tr>
					      	<th class="width_1"></th>
					      	<th class="width_1 visible-left">Sl No.</th>
					      	<th class="width_20">Wiki</th>
					      	<th class="width_1">Actions</th>
					      </tr>
					     </thead>
					     <tbody class="dataTables-Main-Body">
					      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"  ng-repeat="(trIndex, objListItem) in displayedCollection">
					       <td class="width_1">
					       <label class="i-checks m-b-none"> <input type="checkbox" ng-model="objListItem.select" id="section{{trIndex}}"><i></i></label></td>
					       <td class="width_1 visible-left" ng-bind="objListItem.wikiSlNo"></td>
					       <td class="width_20">			       		
					       		<div class="col-xs-12">			       			
									<input class="form-control input-sm bold" id="txtWikiTitle{{trIndex}}" ng-model="objListItem.wikiTitle"  maxlength="100" />
								</div>
					       		<div class="col-xs-12">
					       			<textarea class="form-control input-sm resize-vertical" rows="2" cols="3" 
								   	id="txtWikiAnswer{{trIndex}}" ng-model="objListItem.wikiAnswer" resize="vertical" maxlength="2000"></textarea>
									<label class="col-md-2 control-label pull-right">
										<span><a class="fa fa-mail-reply text-dark text" data-ng-click="showComments =! showComments"> Reply</a></span>
									</label>
									<div class="col-xs-10 padding-top-10" ng-show="showComments">
										<textarea class="form-control input-sm resize-vertical" rows="2" cols="3" 
								   		id="txtReplyComments{{trIndex}}" ng-model="objListItem.wikiReplyComments" resize="vertical" maxlength="2000"></textarea> 
										<label class="col-md-4 control-label pull-right">
											<span>
									          <a class="btn btn-primary btn-small" data-ng-click="sendReplyWiki(objListItem,trIndex)"> Send</a>
									        </span>
									    </label>
									</div>
								</div>
					       </td>
					       <td class="width_1 v-middle">
					       	 <span>
					          <i class="fa fa-save text-success text" data-ng-click="updateWiki(objListItem)"></i>
					         </span>
					        <!--  <span>
					          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteWiki(objListItem)"></i>
					         </span> -->
					       </td>
					      </tr>
					     </tbody>
					    </table>
					    <div class="padding-right-5" id="AddOrRmvebtn">
				           <button ng-click="addWIKIRow(displayedCollection)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
				            <i class="fa fa-plus"></i>
				           </button>
				           <button ng-click="removeWIKIRow(displayedCollection)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
				            <i class="fa fa-trash-o"></i>
				           </button>
					    </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
				   	</div>
			   	<footer class="panel-footer">
			   		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			   	</footer>    	
			</form>		   
		  </div> <!-- /panel-body -->
		</div> <!-- /panel, panel-default -->
	</div> <!-- /panel-default-list -->
</div> <!-- /wrapper-md -->
<script type="text/ng-template" id="wikiModal">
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