import { Plus } from 'lucide-react';
import ContactListView from './view/ContactListView.tsx';
import type { Contact } from './api/contacts.ts';
import { useState } from 'react';
import ContactFormModal from './view/ContactFormModal.tsx';

const deco = [
	{ col: 1, row: 1, cls: 'rounded-br-lg' },
	{ col: 1, row: 2, cls: 'rounded-r-lg' },
	{ col: 1, row: 3, cls: 'rounded-tr-lg' },
	{ col: 2, row: 1, cls: 'rounded-b-lg' },
	{ col: 3, row: 1, cls: 'rounded-bl-lg' },
	{ col: 3, row: 2, cls: 'rounded-l-lg' },
	{ col: 3, row: 3, cls: 'rounded-tl-lg' },
] as const;

function DecoCell({ col, row, cls }: { col: number; row: number; cls: string; key?: number }) {
	return <div className={[`col-start-${col} row-start-${row}`, 'bg-neutral-900', cls].join(' ')} />;
}

function App() {
	const [formOpen, setFormOpen] = useState(false);
	const [editingContact, setEditingContact] = useState<Contact | null>(null);

	function openForCreate() {
		setEditingContact(null);
		setFormOpen(true);
	}

	function openForEdit(contact: Contact) {
		setEditingContact(contact);
		setFormOpen(true);
	}

	function closeForm() {
		setFormOpen(false);
		setEditingContact(null);
	}

	return (
		<div
			className={
				'relative grid min-h-screen grid-cols-[1fr_5fr_1fr] grid-rows-[6rem_6rem_auto] gap-0.5 bg-neutral-800 md:grid-cols-[1fr_4fr_1fr] lg:grid-cols-[1fr_3fr_1fr]'
			}
		>
			<div
				className={
					'sticky top-0 z-10 col-start-2 row-start-2 flex items-center justify-between rounded-lg bg-neutral-900 px-6 outline-2 outline-neutral-800 md:px-8 lg:px-12'
				}
			>
				<h1>Contacts</h1>
				<button
					onClick={openForCreate}
					className={
						'flex cursor-pointer items-center gap-2 rounded-full bg-neutral-800 p-2 sm:rounded-2xl md:px-4 md:py-2'
					}
				>
					<Plus /> <span className={'mr-1 max-sm:hidden'}>Add new</span>
				</button>
			</div>
			<div className={'col-start-2 row-start-3 rounded-t-lg bg-neutral-900 p-6 md:p-8 lg:px-12'}>
				<ContactListView onEdit={openForEdit} />
			</div>
			<ContactFormModal open={formOpen} contact={editingContact} onClose={closeForm} />
			{deco.map((d, i) => (
				<DecoCell key={i} {...d} />
			))}
		</div>
	);
}

export default App;
